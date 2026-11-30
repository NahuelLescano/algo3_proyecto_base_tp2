package edu.fiuba.algo3.entrega_3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.unidad.*;
import edu.fiuba.algo3.modelo.tablero.*;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class EspiralUnitTest {

    @Test
    public void test01ElAnilloDeRadio1TieneLos4VecinosEnOrden() {
        List<Posicion> anillo = new Posicion(3, 3).anillo(1);

        assertEquals(Arrays.asList(new Posicion(2, 3), new Posicion(3, 2),
                new Posicion(3, 4), new Posicion(4, 3)), anillo);
    }

    @Test
    public void test02ElAnilloDeRadio2Tiene8Posiciones() {
        assertEquals(8, new Posicion(3, 3).anillo(2).size());
    }

    @Test
    public void test03EncuentraElEdificioMasCercano() {
        Tablero tablero = new Tablero(new String[] { "E--E", "----" }, new ParserTablero());

        assertEquals(new Posicion(0, 3), tablero.edificioMasCercanoA(new Posicion(0, 2)));
    }

    @Test
    public void test04ElEmpateSeResuelvePorMenorFilaYLuegoMenorColumna() {
        Tablero tablero = new Tablero(new String[] { "E--", "---", "--E" }, new ParserTablero());

        assertEquals(new Posicion(0, 0), tablero.edificioMasCercanoA(new Posicion(1, 1)));
    }

    @Test
    public void test05UnEdificioDestruidoYaNoCuenta() {
        Tablero tablero = new Tablero(new String[] { "E---E" }, new ParserTablero());
        tablero.daniarEn(new Posicion(0, 0), 1);

        assertEquals(new Posicion(0, 4), tablero.edificioMasCercanoA(new Posicion(0, 1)));
    }

    @Test
    public void test06SiNoHayEdificiosDevuelveElOrigen() {
        Tablero tablero = new Tablero(new String[] { "---", "---" }, new ParserTablero());
        Posicion origen = new Posicion(0, 0);

        assertEquals(origen, tablero.edificioMasCercanoA(origen));
    }
}