package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;
import edu.fiuba.algo3.modelo.unidad.iavek.DecisionVek;
import edu.fiuba.algo3.modelo.unidad.iavek.IAVek;

class IAVekTest {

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

    private Tablero tablero(String[] mapa) {
        return new Tablero(mapa, new ParserTablero());
    }

    @Test
    void elVekAtacaUnEdificioSiPuedeAlcanzarlo() {
        String[] mapa = {
                "E-------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = tablero(mapa);
        Vek vek = new VekFactory().crearSaltador();
        tablero.colocarUnidad(vek, new Posicion(0, 2));

        DecisionVek decision = new IAVek().decidir(vek, tablero);

        assertTrue(decision.ataca());
        assertEquals(new Posicion(0, 1), decision.getDestino());
        assertEquals(Direccion.OESTE, decision.getDireccionAtaque());
        assertEquals(new Posicion(0, 0), decision.getCasillaObjetivo());
    }

    @Test
    void elVekAtacaUnMechSiNoHayEdificios() {
        Tablero tablero = tablero(VACIO);
        Vek vek = new VekFactory().crearSaltador();
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(vek, new Posicion(2, 2));
        tablero.colocarUnidad(mech, new Posicion(2, 0));

        DecisionVek decision = new IAVek().decidir(vek, tablero);

        assertTrue(decision.ataca());
        assertEquals(new Posicion(1, 0), decision.getDestino());
        assertEquals(Direccion.SUR, decision.getDireccionAtaque());
    }

    @Test
    void elVekSeAcercaAlEdificioCuandoNoPuedeAtacarlo() {
        String[] mapa = {
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "-------E"
        };
        Tablero tablero = tablero(mapa);
        Vek vek = new VekFactory().crearSaltador();
        tablero.colocarUnidad(vek, new Posicion(0, 0));

        DecisionVek decision = new IAVek().decidir(vek, tablero);

        assertFalse(decision.ataca());
        assertEquals(new Posicion(0, 3), decision.getDestino());
    }

    @Test
    void laDecisionDelVekEsDeterminista() {
        Tablero tablero = tablero(VACIO);
        Vek vek = new VekFactory().crearSaltador();
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(vek, new Posicion(2, 2));
        tablero.colocarUnidad(mech, new Posicion(2, 0));

        IAVek ia = new IAVek();
        DecisionVek primera = ia.decidir(vek, tablero);
        DecisionVek segunda = ia.decidir(vek, tablero);

        assertEquals(primera.getDestino(), segunda.getDestino());
        assertEquals(primera.getDireccionAtaque(), segunda.getDireccionAtaque());
    }
}
