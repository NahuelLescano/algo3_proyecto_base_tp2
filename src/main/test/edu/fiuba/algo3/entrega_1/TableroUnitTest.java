package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class TableroUnitTest {
    private static String[] MAPA_VACIO = {
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------"
    };

    private Tablero tablero;

    @BeforeEach
    public void setUp() {
        this.tablero = new Tablero(MAPA_VACIO, new ParserTablero());
    }

    @Test
    public void buscarUnaPosicionInexistenteDevuelveCasillaInexistente() {
        Casilla casilla = tablero.buscarCasilla(new Posicion(0, 8));

        assertSame(CasillaInexistente.INSTANCIA, casilla);
    }

    @Test
    public void tableroNoPuedeColocarUnaUnidadEnUnaPosicionInexistente() {
        Vek vek = new VekFactory().crearSaltador();
        Posicion posicion = new Posicion(-1, 0);

        assertThrows(
                AccionInvalidaException.class,
                () -> tablero.colocarUnidad(vek, posicion));
    }

    @Test
    public void empujarHaciaUnaCasillaInexistenteNoMueveLaUnidad() {
        Vek vek = new VekFactory().crearSaltador();
        Posicion origen = new Posicion(0, 7);
        tablero.colocarUnidad(vek, origen);

        Casilla casillaOrigen = tablero.buscarCasilla(origen);
        Casilla destino = tablero.vecinaEn(casillaOrigen, Direccion.ESTE);

        assertDoesNotThrow(() -> casillaOrigen.empujarHacia(destino));
        assertEquals(origen, vek.posicionEn(tablero));
    }
}
