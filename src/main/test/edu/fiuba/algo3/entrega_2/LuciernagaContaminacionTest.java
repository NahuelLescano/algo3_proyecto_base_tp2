package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class LuciernagaContaminacionTest {
    private static final String[] MAPA_VACIO = {
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------"
    };
    private VekFactory vekFactory;
    private MechFactory mechFactory;
    private Tablero tablero;

    @BeforeEach
    public void setup() {
        this.vekFactory = new VekFactory();
        this.mechFactory = new MechFactory();
        this.tablero = new Tablero(MAPA_VACIO, new ParserTablero());
    }

    @Test
    void luciernagaContaminaAUnidadImpactadaYDuplicaDanioPosterior() {
        Vek luciernaga = vekFactory.crearLuciernaga();
        Mech objetivo = mechFactory.crearMechDeCombate(); // vida inicial: 3

        Posicion posLuciernaga = new Posicion(2, 1);
        Posicion posObjetivo = new Posicion(2, 4);

        tablero.colocarUnidad(luciernaga, posLuciernaga);
        tablero.colocarUnidad(objetivo, posObjetivo);

        luciernaga.ejecutarAtaque(tablero, Direccion.ESTE);

        // Recibe 1 de daño del escupitajo y queda contaminada (sin empujarse)
        assertEquals(2, objetivo.getVidaActual());
        assertEquals(posObjetivo, objetivo.posicionEn(tablero));

        // Al recibir 1 punto de daño posterior, recibe el doble (2 puntos) por estar
        // contaminada
        objetivo.recibirDanio(1);
        assertEquals(0, objetivo.getVidaActual());
    }

    @Test
    void contaminacionNoSeAcumulaAlImpactarDosVecesConAcido() {
        Vek luciernaga1 = vekFactory.crearLuciernaga();
        Vek luciernaga2 = vekFactory.crearLuciernaga();
        Mech mechResistente = mechFactory.crearMechDeCombate(); // vida inicial: 3

        tablero.colocarUnidad(luciernaga1, new Posicion(2, 0));
        tablero.colocarUnidad(luciernaga2, new Posicion(2, 7));
        tablero.colocarUnidad(mechResistente, new Posicion(2, 2));

        // Primer impacto: 1 de daño -> vida pasa de 3 a 2 y queda contaminada
        luciernaga1.ejecutarAtaque(tablero, Direccion.ESTE);
        assertEquals(2, mechResistente.getVidaActual());

        // Segundo impacto de ácido: no acumula multiplicador extra, aplica el doble de
        // 1 (= 2) -> vida llega a 0
        luciernaga2.ejecutarAtaque(tablero, Direccion.OESTE);
        assertEquals(0, mechResistente.getVidaActual());
    }
}
