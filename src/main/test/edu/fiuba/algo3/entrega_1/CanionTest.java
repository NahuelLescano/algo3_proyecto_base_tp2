package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class CanionTest {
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

    private MechFactory mechFactory;
    private VekFactory vekFactory;
    private Tablero tablero;

    @BeforeEach
    public void setup() {
        this.mechFactory = new MechFactory();
        this.vekFactory = new VekFactory();
        this.tablero = new Tablero(MAPA_VACIO, new ParserTablero());
    }

    @Test
    public void canionDaniaYEmpujaALaPrimeraUnidadEnLinea() {
        Mech mech = mechFactory.crearMechCanon();
        Vek primeraUnidad = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(2, 0));
        tablero.colocarUnidad(primeraUnidad, new Posicion(2, 2));
        int vidaInicial = primeraUnidad.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(2, 6)), tablero);

        assertEquals(vidaInicial - 1, primeraUnidad.getVidaActual());
        assertEquals(new Posicion(2, 3), primeraUnidad.posicionEn(tablero));
    }

    @Test
    public void canionNoAlcanzaALaSegundaUnidadDetrasDeLaPrimera() {
        Mech mech = mechFactory.crearMechCanon();
        Vek primeraUnidad = vekFactory.crearLuciernaga();
        Vek segundaUnidad = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(2, 0));
        tablero.colocarUnidad(primeraUnidad, new Posicion(2, 2));
        tablero.colocarUnidad(segundaUnidad, new Posicion(2, 5));
        int vidaInicialSegunda = segundaUnidad.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(2, 6)), tablero);

        assertEquals(vidaInicialSegunda, segundaUnidad.getVidaActual());
        assertEquals(new Posicion(2, 5), segundaUnidad.posicionEn(tablero));
    }

    @Test
    public void canionSeDetieneAlEncontrarUnaMontania() {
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
        Mech mech = mechFactory.crearMechCanon();
        Vek unidad = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(2, 0));
        tablero.colocarUnidad(unidad, new Posicion(2, 4));
        int vidaInicial = unidad.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(2, 6)), tablero);

        assertEquals(vidaInicial, unidad.getVidaActual());
        assertEquals(new Posicion(2, 4), unidad.posicionEn(tablero));
    }
}
