package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

class AtaqueVekTest {

    private static final String[] VACIO = {
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------"
    };

    private Tablero tablero() {
        return new Tablero(VACIO, new ParserTablero());
    }

    @Test
    void laLuciernagaDisparaHaciaElSur() {
        Tablero tablero = tablero();
        Vek luciernaga = new VekFactory().crearLuciernaga();
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(1, 2));
        tablero.colocarUnidad(mech, new Posicion(3, 2));

        luciernaga.ejecutarAtaque(tablero, new Posicion(1, 2), new Posicion(5, 2));

        assertEquals(2, mech.getVidaActual());
    }

    @Test
    void laLuciernagaDisparaHaciaElNorte() {
        Tablero tablero = tablero();
        Vek luciernaga = new VekFactory().crearLuciernaga();
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(3, 2));
        tablero.colocarUnidad(mech, new Posicion(1, 2));

        luciernaga.ejecutarAtaque(tablero, new Posicion(3, 2), new Posicion(0, 2));

        assertEquals(2, mech.getVidaActual());
    }

    @Test
    void laLuciernagaSoloPuedeAtacarAlPrimerObjetivoDeLaLinea() {
        Tablero tablero = tablero();
        Vek luciernaga = new VekFactory().crearLuciernaga();
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(1, 2));
        tablero.colocarUnidad(mech, new Posicion(3, 2));

        assertTrue(luciernaga.puedeAtacarA(new Posicion(1, 2), new Posicion(3, 2), tablero));
        assertFalse(luciernaga.puedeAtacarA(new Posicion(1, 2), new Posicion(4, 2), tablero));
    }
}
