package edu.fiuba.algo3.entrega_3;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.partida.ContadorDeTurnos;
import edu.fiuba.algo3.modelo.partida.ManejadorFinDePartida;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.partida.juego.MechsDestruidos;
import edu.fiuba.algo3.modelo.partida.juego.RedElectricaAgotada;
import edu.fiuba.algo3.modelo.partida.juego.TurnosCompletados;
import edu.fiuba.algo3.modelo.unidad.ia.ReglaDeComportamiento;
import edu.fiuba.algo3.modelo.unidad.ia.ReglaAtacar;
import edu.fiuba.algo3.modelo.unidad.ia.ReglaAcercarse;
import edu.fiuba.algo3.modelo.unidad.ia.ObjetivoEdificio;
import edu.fiuba.algo3.modelo.unidad.ia.ObjetivoMech;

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

        ReglaDeComportamiento ia = new ReglaAtacar(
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
    public void completarCincoTurnosProduceVictoria() {

        Juego juego = crearJuego();

        boolean[] resultado = {false};

        ManejadorFinDePartida manejador = new ManejadorFinDePartida() {
            @Override
            public void alGanar() {
                resultado[0] = true;
            }

            @Override
            public void alPerder() {
                fail("La partida no debería terminar en derrota.");
            }
        };

        // Se completan los cinco turnos
        for (int i = 0; i < 5; i++) {
            juego.avanzarTurno();
        }

        juego.verificarFinDePartida(manejador);

        assertTrue(resultado[0]);
    }

    @Test
    public void agotarRedElectricaProduceDerrota() {

        Juego juego = crearJuego();

        ManejadorFinDePartida manejador = new ManejadorFinDePartida() {
            @Override
            public void alGanar() {
                fail("La partida no debería terminar en victoria.");
            }

            @Override
            public void alPerder() {
                resultado[0] = true;
            }

            private final boolean[] resultado = {false};
        };

        // Se destruyen los cinco edificios del escenario
        for (Posicion posicion : juego.getTablero().posicionesDeEdificios()) {
            juego.getTablero().buscarCasilla(posicion).recibirImpacto(1);
        }

        juego.verificarFinDePartida(manejador);
    }

    @Test
    public void destruirLosTresMechsProduceDerrota() {

        Juego juego = crearJuego();

        boolean[] resultado = {false};

        ManejadorFinDePartida manejador = new ManejadorFinDePartida() {
            @Override
            public void alGanar() {
                fail("La partida no debería terminar en victoria.");
            }

            @Override
            public void alPerder() {
                resultado[0] = true;
            }
        };

        for (Mech mech : juego.getMechs()) {
            mech.morir();
        }

        juego.verificarFinDePartida(manejador);

        assertTrue(resultado[0]);
    }
    
    @Test
    public void partidaPuedeRecorrerSusFasesHastaFinalizar() {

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
        
        juego.generarVeksIniciales(1);

        while (!finalizada[0] && juego.getTurnoActual() <= 5) {

            // 1. Fase Vek: los Vek realizan sus acciones y anuncian ataques
            juego.ejecutarFaseActual();
            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            // 2. Fase del jugador
            juego.ejecutarFaseActual();

            // Los Mechs puedan consultar sus movimientos y objetivos
            for (Mech mech : juego.getMechsVivos()) {
                assertNotNull(juego.obtenerCasillasAlcanzables(mech));
                assertNotNull(juego.obtenerObjetivosValidos(mech));
            }

            // 3. Finalizamos la fase del jugador. Se ejecuta la Fase de Resolución
            juego.finalizarFaseJugador();
            juego.verificarFinDePartida(manejador);

            if (finalizada[0]) {
                break;
            }

            // 4. Fase de Emergencia: resuelve emergencias y avanza el turno
            juego.ejecutarFaseActual();
            juego.verificarFinDePartida(manejador);
        }

        assertTrue(finalizada[0],
                "La partida debería haber finalizado.");

        assertNotEquals(victoria[0], derrota[0],
                "La partida debe terminar en victoria o derrota, pero no en ambas.");
    }
}
