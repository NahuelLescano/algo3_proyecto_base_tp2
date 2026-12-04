package edu.fiuba.algo3.entrega_3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Comparator;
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

public class PartidaCompletaTest {

    private Juego crearJuego() {

        String[] mapa = {
            "--------",
            "--E-----",
            "--------",
            "----E---",
            "--------",
            "------E-",
            "--------",
            "-E----E-"
        };

        Tablero tablero = new Tablero(mapa, new ParserTablero());

        RedElectrica red = new RedElectrica();

        MechFactory fabrica = new MechFactory();

        List<Mech> mechs = new ArrayList<>();
        mechs.add(fabrica.crearMechDeCombate());
        mechs.add(fabrica.crearMechCanon());
        mechs.add(fabrica.crearMechArtillero());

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
    public void partidaCompletaPuedeEjecutarseHastaFinalizar() {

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

        // Se genera un Vek inicial para comenzar la partida
        juego.generarVeksIniciales(1);

        boolean huboMovimientoDeMech = false;

        // Se ejecuta la partida mientras no haya terminado
        while (!finalizada[0] &&
               juego.getTurnoActual() <= juego.getTurnosTotales()) {

            // 1. Fase Vek: la IA hace actuar a los Veks
            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            assertEquals("Fase del Jugador", juego.getNombreFaseActual());

            // 2. Fase del jugador: se reinician los turnos de los Mechs
            juego.ejecutarFaseActual();

            // Los Mechs realizan sus acciones
            for (Mech mech : juego.getMechsVivos()) {

                List<Casilla> alcanzables =
                    juego.obtenerCasillasAlcanzables(mech);

                // Se busca una casilla alcanzable distinta de la actual.
                Casilla destino = alcanzables.stream()
                    .filter(casilla ->
                        !casilla.getPosicion().equals(mech.posicion()))
                    .min(Comparator.comparingInt(casilla ->
                        distanciaAlVekMasCercano(
                            casilla.getPosicion(),
                            juego.getVeksVivos()
                        )
                    ))
                    .orElse(null);

                // Si hay un destino, el Mech se mueve
                if (destino != null) {
                    juego.moverMech(mech, destino.getPosicion());
                    huboMovimientoDeMech = true;
                }

                // Después del movimiento, se buscan objetivos válidos
                List<Casilla> objetivos =
                    juego.obtenerObjetivosValidos(mech);

                // Si hay un Vek en una posición válida, el Mech lo ataca
                for (Vek vek : juego.getVeksVivos()) {

                    boolean puedeAtacar = objetivos.stream()
                        .anyMatch(casilla ->
                            casilla.getPosicion().equals(vek.posicion())
                        );

                    if (puedeAtacar) {
                        juego.atacarConMech(mech, vek.posicion());
                        break;
                    }
                }

                juego.verificarFinDePartida(manejador);

                if (finalizada[0]) {
                    break;
                }
            }

            if (finalizada[0]) {
                break;
            }

            // 3. Finaliza la fase del jugador y se resuelve los ataques anunciados por los Veks.
            juego.finalizarFaseJugador();

            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            assertEquals("Fase Emergencia", juego.getNombreFaseActual());

            // 4. Se resuelven las emergencias y avanza el turno
            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);
        }

        assertTrue(huboMovimientoDeMech,
            "Al menos un Mech debería haber podido moverse.");

        assertTrue(finalizada[0],
            "La partida debería finalizar.");

        assertTrue(victoria[0] || derrota[0],
            "La partida debería terminar en victoria o derrota.");

        assertFalse(victoria[0] && derrota[0],
            "La partida no puede terminar en victoria y derrota simultáneamente.");
    }

    private int distanciaAlVekMasCercano(
        Posicion posicion,
        List<Vek> veks
    ) {
        if (veks.isEmpty()) {
            return 0;
        }

        return veks.stream()
            .mapToInt(vek -> posicion.distanciaA(vek.posicion()))
            .min()
            .orElse(0);
    }
    
    @Test
    public void jugadorPuedeMoverUnMechAtacarYContinuarLaPartida() {
        Juego juego = crearJuego();

        juego.ejecutarFaseActual();

        juego.ejecutarFaseActual();

        assertEquals("Fase del Jugador", juego.getNombreFaseActual());

        Mech mech = juego.getMechs().get(0);

        Posicion posicionInicial = mech.posicion();

        Casilla destino = juego.obtenerCasillasAlcanzables(mech)
            .stream()
            .filter(c -> !c.getPosicion().equals(posicionInicial))
            .findFirst()
            .orElseThrow();

        juego.moverMech(mech, destino.getPosicion());

        assertEquals(destino.getPosicion(), mech.posicion());

        juego.finalizarFaseJugador();

        assertEquals("Fase Emergencia", juego.getNombreFaseActual());

        juego.ejecutarFaseActual();

        assertEquals("Fase Vek", juego.getNombreFaseActual());
    }
}
