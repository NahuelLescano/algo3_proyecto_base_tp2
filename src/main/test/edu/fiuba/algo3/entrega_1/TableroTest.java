package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class TableroTest {

    private static final String[] MAPA_VALIDO = {
            "-MM-----",
            "--------",
            "---E----",
            "-X------",
            "-----E--",
            "--------",
            "--A-----",
            "-----X--"
            // - suelo, M montaña, E edificio, X acido, A agua
    };

    private MechFactory mechFactory;
    private VekFactory vekFactory;

    @BeforeEach
    public void setUp() {
        this.mechFactory = new MechFactory();
        this.vekFactory = new VekFactory();
    }

    @Test
    public void test01DimensionYLimitesTablero() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());

        assertNotSame(CasillaInexistente.INSTANCIA, tablero.buscarCasilla(new Posicion(7, 7)));
        assertSame(CasillaInexistente.INSTANCIA, tablero.buscarCasilla(new Posicion(8, 7)));
    }

    @Test
    public void test02SueloPermiteTransitarSinEfectos() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());
        Mech mech = mechFactory.crearMechCanon();
        tablero.colocarUnidad(mech, new Posicion(0, 0));
        int vidaInicial = mech.getVidaActual();

        Casilla origen = tablero.buscarCasilla(new Posicion(0, 0));
        origen.empujarHacia(tablero.vecinaEn(origen, Direccion.SUR));

        assertEquals(new Posicion(1, 0), mech.posicionEn(tablero));
        mech.recibirDanio(1);
        assertEquals(vidaInicial - 1, mech.getVidaActual());
    }

    @Test
    public void test03MontaniaBloqueaYDaniaAlChocar() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());
        Vek vek = vekFactory.crearLuciernaga();
        tablero.colocarUnidad(vek, new Posicion(0, 0));
        int vidaInicial = vek.getVidaActual();

        Casilla origen = tablero.buscarCasilla(new Posicion(0, 0));
        Casilla montania = tablero.vecinaEn(origen, Direccion.ESTE); // (0, 1)
        origen.empujarHacia(montania);

        assertFalse(montania.esEdificio());
        assertEquals(new Posicion(0, 0), vek.posicionEn(tablero));
        assertEquals(vidaInicial - 1, vek.getVidaActual());
    }

    @Test
    public void test04EdificioSeCargaEnLaPosicionIndicada() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());

        assertTrue(tablero.buscarCasilla(new Posicion(2, 3)).esEdificio());
    }

    @Test
    public void test05AguaHundeUnidadTerrestre() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());
        Vek vek = vekFactory.crearLuciernaga();
        tablero.colocarUnidad(vek, new Posicion(6, 1));

        Casilla origen = tablero.buscarCasilla(new Posicion(6, 1));
        origen.empujarHacia(tablero.vecinaEn(origen, Direccion.ESTE)); // (6, 2) Agua

        assertFalse(vek.estaVivo());
    }

    @Test
    public void test06AcidoContaminaUnidadTerrestre() {
        Tablero tablero = new Tablero(MAPA_VALIDO, new ParserTablero());
        Mech mech = mechFactory.crearMechCanon();
        tablero.colocarUnidad(mech, new Posicion(7, 4));
        int vidaInicial = mech.getVidaActual();

        Casilla origen = tablero.buscarCasilla(new Posicion(7, 4));
        origen.empujarHacia(tablero.vecinaEn(origen, Direccion.ESTE)); // (7, 5) Acido

        mech.recibirDanio(1);
        assertEquals(vidaInicial - 2, mech.getVidaActual());
    }
}
