package edu.fiuba.algo3.entrega_3;


import org.junit.jupiter.api.Test;


import static org.mockito.Mockito.mock;

import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.*;


public class TableroIAUnitTest2 {

    @Test
    public void test01PosicionesDeEdificios() {
        Tablero tablero = new Tablero(new String[] { "E-", "-E" }, new ParserTablero());

        List<Posicion> edificios = tablero.posicionesDeEdificios();

        assertEquals(2, edificios.size());
        assertTrue(edificios.contains(new Posicion(0, 0)));
        assertTrue(edificios.contains(new Posicion(1, 1)));
    }

    @Test
    public void test02PosicionesDeMechsSoloIncluyeMechsVivos() {
        Tablero tablero = new Tablero(new String[] { "--" }, new ParserTablero());
        Mech mech = new MechFactory().crearMechCanon();
        tablero.colocarUnidad(mech, new Posicion(0, 1));
        tablero.colocarUnidad(mock(Unidad.class), new Posicion(0, 0));

        assertEquals(Arrays.asList(new Posicion(0, 1)), tablero.posicionesDeMechs());

        mech.morir();
        assertTrue(tablero.posicionesDeMechs().isEmpty());
    }
    
    @Test
    public void test06UnTerrestreNoTerminaEnAguaPeroPuedeCruzarla() {
        Tablero tablero = new Tablero(new String[] { "-A-" }, new ParserTablero());

        List<Posicion> destinos = new Terrestre().destinosPara(tablero, new Posicion(0, 0), 2);

        assertEquals(Arrays.asList(new Posicion(0, 0), new Posicion(0, 2)), destinos);
    }

    @Test
    public void test07LosDestinosSeOrdenanPorFilaYLuegoColumnaEIncluyenElOrigen() {
        Tablero tablero = new Tablero(new String[] { "---", "---" }, new ParserTablero());

        List<Posicion> destinos = new Volador().destinosPara(tablero, new Posicion(1, 1), 1);

        assertEquals(Arrays.asList(new Posicion(0, 1), new Posicion(1, 0),
                new Posicion(1, 1), new Posicion(1, 2)), destinos);
    }
}
