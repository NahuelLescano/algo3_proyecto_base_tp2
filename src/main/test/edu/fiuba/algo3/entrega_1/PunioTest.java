package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class PunioTest {

    @Test
    public void punioCausaDosDanioYEmpujaUnaCasilla() {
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
        Tablero tablero = new Tablero(mapa, new ParserTablero());
        Mech mech = new MechFactory().crearMechDeCombate();
        Vek luciernaga = new VekFactory().crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(2, 2));
        tablero.colocarUnidad(luciernaga, new Posicion(2, 3));
        int vidaInicial = luciernaga.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(2, 3)), tablero);

        assertEquals(vidaInicial - 2, luciernaga.getVidaActual());
        assertEquals(new Posicion(2, 4), luciernaga.posicionEn(tablero));
    }

    @Test
    public void punioNoPuedeAtacarFueraDelTablero() {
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

        Tablero tablero = new Tablero(mapa, new ParserTablero());

        Punio punio = new Punio();

        Casilla origen = tablero.buscarCasilla(new Posicion(0, 8));
        Casilla objetivo = tablero.buscarCasilla(new Posicion(0, 8));

        assertThrows(
                AtaqueInvalidoException.class,
                () -> punio.atacar(tablero, origen, objetivo));
    }
}
