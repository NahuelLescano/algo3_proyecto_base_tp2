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

public class ArtilleriaTest {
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
    public void setUp() {
        this.mechFactory = new MechFactory();
        this.vekFactory = new VekFactory();
        this.tablero = new Tablero(MAPA_VACIO, new ParserTablero());
    }

    @Test
    public void artilleriaDaniaAlObjetivoCentral() {
        Mech mech = mechFactory.crearMechArtillero();
        Vek centro = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(3, 0));
        tablero.colocarUnidad(centro, new Posicion(3, 3));
        int vidaInicial = centro.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(3, 3)), tablero);

        assertEquals(vidaInicial - 1, centro.getVidaActual());
    }

    @Test
    public void artilleriaNoEmpujaAlObjetivoCentral() {
        Mech mech = mechFactory.crearMechArtillero();
        Vek centro = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(3, 0));
        tablero.colocarUnidad(centro, new Posicion(3, 3));

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(3, 3)), tablero);

        assertEquals(new Posicion(3, 3), centro.posicionEn(tablero));
    }

    @Test
    public void artilleriaEmpujaALasCuatroCasillasAdyacentesHaciaAfuera() {
        Mech mech = mechFactory.crearMechArtillero();
        Vek norte = vekFactory.crearLuciernaga();
        Vek sur = vekFactory.crearLuciernaga();
        Vek este = vekFactory.crearLuciernaga();
        Vek oeste = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(3, 0));
        tablero.colocarUnidad(norte, new Posicion(2, 3));
        tablero.colocarUnidad(sur, new Posicion(4, 3));
        tablero.colocarUnidad(este, new Posicion(3, 4));
        tablero.colocarUnidad(oeste, new Posicion(3, 2));

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(3, 3)), tablero);

        assertEquals(new Posicion(1, 3), norte.posicionEn(tablero));
        assertEquals(new Posicion(5, 3), sur.posicionEn(tablero));
        assertEquals(new Posicion(3, 5), este.posicionEn(tablero));
        assertEquals(new Posicion(3, 1), oeste.posicionEn(tablero));
    }

    @Test
    public void artilleriaNoDaniaUnidadesAdyacentesSiNoChocan() {
        Mech mech = mechFactory.crearMechArtillero();
        Vek adyacente = vekFactory.crearLuciernaga();

        tablero.colocarUnidad(mech, new Posicion(3, 0));
        tablero.colocarUnidad(adyacente, new Posicion(2, 3));
        int vidaInicial = adyacente.getVidaActual();

        mech.iniciarAtaque(tablero.buscarCasilla(new Posicion(3, 3)), tablero);

        assertEquals(vidaInicial, adyacente.getVidaActual());
    }
}
