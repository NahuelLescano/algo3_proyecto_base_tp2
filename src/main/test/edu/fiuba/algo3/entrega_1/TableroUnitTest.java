package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class TableroUnitTest {

    private Tablero crearTablero() {
        String[] mapa = {
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };

        return new Tablero(mapa, new ParserTablero());
    }

    @Test
    void tableroNoPuedeDaniarUnaPosicionInexistente() {
        Tablero tablero = crearTablero();
        Posicion posicion = new Posicion(0, 8);

        assertThrows(
                AccionInvalidaException.class,
                () -> tablero.daniarEn(posicion, 2)
        );
    }

    @Test
    void tableroNoPuedeColocarUnaUnidadEnUnaPosicionInexistente() {
        Tablero tablero = crearTablero();
        Posicion posicion = new Posicion(-1, 0);

        assertThrows(
                AccionInvalidaException.class,
                () -> tablero.colocarUnidad(null, posicion)
        );
    }

    @Test
    void empujarHaciaUnaCasillaInexistenteNoMueveLaUnidad() {
        Tablero tablero = crearTablero();
        Vek vek = new VekFactory().crearSaltador();
        Posicion origen = new Posicion(0, 7);
        tablero.colocarUnidad(vek, origen);

        assertDoesNotThrow(() -> tablero.empujar(origen, Direccion.ESTE));
        assertEquals(origen, vek.posicion());
    }
}
