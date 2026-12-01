package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

class MovimientoRangoTest {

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

    private static final String[] PASILLO_CON_MONTANIA = {
            "---M----",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM"
    };

    private static final String[] PASILLO_CON_AGUA = {
            "-A------",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM",
            "MMMMMMMM"
    };

    private Tablero tablero(String[] mapa) {
        return new Tablero(mapa, new ParserTablero());
    }

    @Test
    void unMechAlcanzaComoMaximoTresCasillas() {
        Tablero tablero = tablero(VACIO);
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(mech, new Posicion(0, 0));

        List<Posicion> alcanzables = mech.casillasAlcanzables(tablero);

        assertTrue(alcanzables.contains(new Posicion(0, 3)));
        assertTrue(alcanzables.contains(new Posicion(3, 0)));
        assertFalse(alcanzables.contains(new Posicion(0, 4)));
    }

    @Test
    void unMechNoPuedeAtravesarUnaMontania() {
        Tablero tablero = tablero(PASILLO_CON_MONTANIA);
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(mech, new Posicion(0, 0));

        List<Posicion> alcanzables = mech.casillasAlcanzables(tablero);

        assertTrue(alcanzables.contains(new Posicion(0, 2)));
        assertFalse(alcanzables.contains(new Posicion(0, 3)));
        assertFalse(alcanzables.contains(new Posicion(0, 4)));
    }

    @Test
    void unMechNoPuedeAtravesarOtraUnidad() {
        Tablero tablero = tablero(VACIO);
        Mech mech = new MechFactory().crearMechDeCombate();
        Vek vek = new VekFactory().crearSaltador();
        tablero.colocarUnidad(mech, new Posicion(0, 0));
        tablero.colocarUnidad(vek, new Posicion(0, 1));

        List<Posicion> alcanzables = mech.casillasAlcanzables(tablero);

        assertFalse(alcanzables.contains(new Posicion(0, 1)));
        assertTrue(alcanzables.contains(new Posicion(1, 1)));
    }

    @Test
    void elAvisponPuedeVolarSobreUnaMontaniaPeroNoPosarseEnElla() {
        Tablero tablero = tablero(PASILLO_CON_MONTANIA);
        Vek avispon = new VekFactory().crearAvispon();
        tablero.colocarUnidad(avispon, new Posicion(0, 0));

        List<Posicion> alcanzables = avispon.casillasAlcanzables(tablero);

        assertTrue(alcanzables.contains(new Posicion(0, 2)));
        assertTrue(alcanzables.contains(new Posicion(0, 4)));
        assertFalse(alcanzables.contains(new Posicion(0, 3)));
    }

    @Test
    void unVekTerrestreNoPuedeEntrarAlAgua() {
        Tablero tablero = tablero(PASILLO_CON_AGUA);
        Vek saltador = new VekFactory().crearSaltador();
        tablero.colocarUnidad(saltador, new Posicion(0, 0));

        List<Posicion> alcanzables = saltador.casillasAlcanzables(tablero);

        assertFalse(alcanzables.contains(new Posicion(0, 1)));
        assertFalse(alcanzables.contains(new Posicion(0, 2)));
    }

    @Test
    void unMechSumergidoVuelveAPoderAtacarAlSalirDelAgua() {
        Tablero tablero = tablero(PASILLO_CON_AGUA);
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(mech, new Posicion(0, 0));

        tablero.moverUnidad(mech, new Posicion(0, 1));
        assertFalse(mech.puedeAtacar());

        tablero.moverUnidad(mech, new Posicion(0, 2));
        assertTrue(mech.puedeAtacar());
    }
}
