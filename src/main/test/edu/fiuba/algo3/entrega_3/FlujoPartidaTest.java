package edu.fiuba.algo3.entrega_3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.partida.juego.*;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.*;
import edu.fiuba.algo3.modelo.unidad.ia.*;

public class FlujoPartidaTest {

    private Juego crearJuego() {

        String[] mapa = {
            "E------E",
            "--------",
            "--------",
            "---E----",
            "--------",
            "--------",
            "--------",
            "E------E"
        };

        Tablero tablero = new Tablero(mapa, new ParserTablero());

        RedElectrica red = new RedElectrica();

        MechFactory fabricaMechs = new MechFactory();

        List<Mech> mechs = new ArrayList<>();
        mechs.add(fabricaMechs.crearMechDeCombate());
        mechs.add(fabricaMechs.crearMechCanon());
        mechs.add(fabricaMechs.crearMechArtillero());

        ContadorDeTurnos turnos = new ContadorDeTurnos(5);

        ReglaDeComportamiento ia =
            new ReglaAtacar(
                new ObjetivoEdificio(),
                new ReglaAtacar(
                    new ObjetivoMech(),
                    new ReglaAcercarse()
                )
            );

        List<CondicionDeFin> condiciones = new ArrayList<>();

        condiciones.add(new MechsDestruidos(mechs));
        condiciones.add(new RedElectricaAgotada(red));
        condiciones.add(new TurnosCompletados(turnos));

        return new Juego(
            tablero,
            red,
            mechs,
            condiciones,
            turnos,
            ia,
            new Random(42)
        );
    }

    @Test
    public void jugadorPuedeJugarUnaPartidaCompletaHastaSuFinalizacion() {

        Juego juego = crearJuego();

        boolean[] finalizada = {false};
        boolean[] victoria = {false};
        boolean[] derrota = {false};

        ManejadorFinDePartida manejador = new ManejadorFinDePartida() {

            @Override
            public void alGanar() {
                finalizada[0] = true;
                victoria[0] = true;
            }

            @Override
            public void alPerder() {
                finalizada[0] = true;
                derrota[0] = true;
            }
        };

        // PRIMER TURNO

        // Se ejecuta la fase de los Vek
        juego.ejecutarFaseActual();

        // 2. Comienza la fase del jugador
        juego.ejecutarFaseActual();

        assertEquals("Fase del Jugador", juego.getNombreFaseActual());

        // Elegimos el Mech de Combate.
        Mech mech = juego.getMechs().get(0);

        // Buscamos un destino al que pueda moverse y que permita atacar a un Vek después.
        Posicion destino = buscarDestinoConEspacioParaEmpuje(juego, mech);

        assertNotNull(destino, "El Mech debería tener un destino válido.");

        Direccion direccion = buscarDireccionConEspacioParaEmpuje(
            juego.getTablero(), destino
        );

        assertNotNull(direccion);

        // Creamos una Luciérnaga en una posición adyacente al destino del Mech.
        Posicion posicionVek = destino.desplazar(direccion);

        Posicion posicionEsperadaVek =
            posicionVek.desplazar(direccion);

        Vek vek = new VekFactory().crearLuciernaga();

        juego.getTablero().colocarUnidad(vek, posicionVek);
        juego.agregarVek(vek);

        int vidaInicialVek = vek.getVidaActual();

        // El jugador mueve el Mech
        juego.moverMech(mech, destino);

        assertEquals(destino, mech.posicion());

        // Comprobamos que el Mech puede atacar a la Luciérnaga.
        assertTrue(
            juego.obtenerObjetivosValidos(mech).stream()
                .anyMatch(c -> c.getPosicion().equals(posicionVek))
        );

        // El jugador ataca
        juego.atacarConMech(mech, posicionVek);

        // Comprobamos el daño y el empuje
        assertEquals(vidaInicialVek - 2, vek.getVidaActual());

        assertEquals(posicionEsperadaVek, vek.posicion());

        // El jugador termina su fase.
        juego.finalizarFaseJugador();

        // La resolución se ejecuta dentro de finalizarFaseJugador()
        assertEquals("Fase Emergencia", juego.getNombreFaseActual());

        // Se ejecuta la fase de emergencia
        juego.ejecutarFaseActual();

        assertEquals(2, juego.getTurnoActual());

        // RESTO DE LA PARTIDA

        // Continuamos ejecutando las fases reales hasta que se produzca una victoria o una derrota.

        while (!finalizada[0]
                && juego.getTurnoActual() <= juego.getTurnosTotales()) {

            // Fase Vek: ejecuta la IA.
            assertEquals("Fase Vek", juego.getNombreFaseActual());

            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            // Fase del jugador.
            assertEquals("Fase del Jugador", juego.getNombreFaseActual());

            juego.ejecutarFaseActual();

            // En este test, durante los turnos restantes, el jugador decide no realizar más acciones

            juego.finalizarFaseJugador();

            // Se resolvieron los ataques anunciados por los Vek
            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            // Fase de emergencia
            assertEquals("Fase Emergencia", juego.getNombreFaseActual());

            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);
        }

        assertTrue(finalizada[0], "La partida debería haber finalizado.");

        assertTrue(
            victoria[0] ^ derrota[0],
            "La partida debería terminar en victoria o derrota, pero no en ambas."
        );
    }

    private Posicion buscarDestinoConEspacioParaEmpuje(
            Juego juego, Mech mech) {

        for (Casilla casilla : juego.obtenerCasillasAlcanzables(mech)) {

            Posicion destino = casilla.getPosicion();

            if (destino.equals(mech.posicion())) {
                continue;
            }

            if (buscarDireccionConEspacioParaEmpuje(
                    juego.getTablero(), destino) != null) {
                return destino;
            }
        }

        return null;
    }

    private Direccion buscarDireccionConEspacioParaEmpuje(
            Tablero tablero, Posicion posicion) {

        for (Direccion direccion : Direccion.values()) {

            Posicion posicionVek = posicion.desplazar(direccion);

            Posicion posicionEmpuje =
                posicionVek.desplazar(direccion);

            if (esSueloLibre(tablero, posicionVek)
                    && esSueloLibre(tablero, posicionEmpuje)) {
                return direccion;
            }
        }

        return null;
    }

    private boolean esSueloLibre(Tablero tablero, Posicion posicion) {

        List<Casilla> libres = new ArrayList<>();

        tablero.buscarCasilla(posicion).agregarSiEsSueloLibreA(libres);

        return !libres.isEmpty();
    }
}
