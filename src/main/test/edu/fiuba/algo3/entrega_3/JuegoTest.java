package edu.fiuba.algo3.entrega_3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.partida.juego.*;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.*;
import edu.fiuba.algo3.modelo.unidad.ia.*;

public class JuegoTest {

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
        
        // Creamos los Mechs

        MechFactory fabricaMechs = new MechFactory();
        List<Mech> mechs = new ArrayList<>();
        mechs.add(fabricaMechs.crearMechDeCombate());
        mechs.add(fabricaMechs.crearMechCanon());
        mechs.add(fabricaMechs.crearMechArtillero());
        
        // Creamos los Veks
        VekFactory fabricaVeks = new VekFactory();
        List<Vek> veks = new ArrayList<>();
        veks.add(fabricaVeks.crearSaltador());
        veks.add(fabricaVeks.crearLuciernaga());
        veks.add(fabricaVeks.crearAvispon());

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
        
        // Colocamos los Veks después de crear el juego.
        Posicion posicion1 = new Posicion(2, 2);
        Posicion posicion2 = new Posicion(3, 5);
        Posicion posicion3 = new Posicion(6, 3);

        tablero.colocarUnidad(veks.get(0), posicion1);
        tablero.colocarUnidad(veks.get(1), posicion2);
        tablero.colocarUnidad(veks.get(2), posicion3);

        for (Vek vek : veks) {
            juego.agregarVek(vek);
        }

        return juego;
    }

    @Test
    public void partidaPuedeEjecutarElFlujoCompletoHastaFinalizar() {

        // 1. Preparamos el juego
        Juego juego = crearJuego();

        // 2. Preparamos un manejador para detectar el resultado.
        boolean[] huboVictoria = {false};
        boolean[] huboDerrota = {false};

        ManejadorFinDePartida manejador = new ManejadorFinDePartida() {

            @Override
            public void alGanar() {
                huboVictoria[0] = true;
            }

            @Override
            public void alPerder() {
                huboDerrota[0] = true;
            }
        };

        // 3. Recorremos los turnos mientras la partida siga en curso.
        while (!huboVictoria[0] && !huboDerrota[0]) {

            // A. FASE VEK
            assertEquals("Fase Vek", juego.getNombreFaseActual());

            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);

            if (huboVictoria[0] || huboDerrota[0]) {
                break;
            }

            // B. FASE DEL JUGADOR
            assertEquals("Fase del Jugador", juego.getNombreFaseActual());

            Mech mech = juego.getMechs().get(0);

            List<Casilla> casillasAlcanzables =
                juego.obtenerCasillasAlcanzables(mech);

            assertFalse(casillasAlcanzables.isEmpty());

            Posicion destino = casillasAlcanzables.get(0).getPosicion();

            juego.moverMech(mech, destino);

            assertEquals(destino, mech.posicion());

            List<Casilla> objetivosValidos =
                juego.obtenerObjetivosValidos(mech);

            assertFalse(objetivosValidos.isEmpty());

            Posicion objetivo = objetivosValidos.get(0).getPosicion();

            juego.atacarConMech(mech, objetivo);

            juego.finalizarFaseJugador();

            juego.verificarFinDePartida(manejador);

            if (huboVictoria[0] || huboDerrota[0]) {
                break;
            }

            // D. FASE DE EMERGENCIA
            assertEquals("Fase Emergencia", juego.getNombreFaseActual());

            juego.ejecutarFaseActual();

            juego.verificarFinDePartida(manejador);
            
            
            // Avanzó el turno
            assertEquals(turnoAnterior + 1, juego.getTurnoActual());
        }

        // 4. Comprobamos el resultado.
        assertTrue(huboVictoria[0] || huboDerrota[0]);
        assertFalse(huboVictoria[0] && huboDerrota[0]);
    }
}
