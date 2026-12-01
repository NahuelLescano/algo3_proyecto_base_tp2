package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class ColisionTest {

    private MechFactory mechFactory;
    private VekFactory vekFactory;

    @BeforeEach
    public void setup() {
        this.mechFactory = new MechFactory();
        this.vekFactory = new VekFactory();
    }

    @Test
    public void testEmpujarUnidadContraOtraUnidadProvocaColision() {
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
        Mech mech = mechFactory.crearMechDeCombate();
        Vek vek = vekFactory.crearSaltador();

        Posicion posicionMech = new Posicion(2, 2);
        Posicion posicionVek = new Posicion(2, 3);

        tablero.colocarUnidad(mech, posicionMech);
        tablero.colocarUnidad(vek, posicionVek);

        int vidaInicialMech = mech.getVidaActual();
        int vidaInicialVek = vek.getVidaActual();

        Casilla origen = tablero.buscarCasilla(posicionMech);
        origen.empujarHacia(tablero.vecinaEn(origen, Direccion.ESTE));

        assertEquals(posicionMech, mech.posicionEn(tablero));
        assertEquals(posicionVek, vek.posicionEn(tablero));
        assertEquals(vidaInicialMech - 1, mech.getVidaActual());
        assertEquals(vidaInicialVek - 1, vek.getVidaActual());
    }

    @Test
    public void testEmpujarUnidadContraMontaniaProvocaColision() {
        String[] mapa = {
                "--------",
                "--------",
                "--M-----",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = new Tablero(mapa, new ParserTablero());
        Mech mech = mechFactory.crearMechDeCombate();

        Posicion posicionMech = new Posicion(2, 1);
        tablero.colocarUnidad(mech, posicionMech);

        int vidaInicial = mech.getVidaActual();

        Casilla origen = tablero.buscarCasilla(posicionMech);
        Casilla montania = tablero.vecinaEn(origen, Direccion.ESTE);
        origen.empujarHacia(montania);

        assertEquals(posicionMech, mech.posicionEn(tablero));
        assertEquals(vidaInicial - 1, mech.getVidaActual());
        assertFalse(montania.esEdificio());
    }
}
