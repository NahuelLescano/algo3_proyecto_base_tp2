package edu.fiuba.algo3.entrega_3;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;

import java.util.Random;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.*;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;
import edu.fiuba.algo3.modelo.unidad.ia.*;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.arma.vek.*;

public class BlancoLuciernagaUnitTest {

    private Vek luciernaga;

    @BeforeEach
    public void preparar() {
        luciernaga = new VekFactory().crearLuciernaga();
    }

    @Test
    public void test01ElBlancoEsLaPrimeraUnidadEnLaLinea() {
        Tablero tablero = new Tablero(new String[] { "-----" }, new ParserTablero());
        tablero.colocarUnidad(new MechFactory().crearMechCanon(), new Posicion(0, 3));

        assertEquals(new Posicion(0, 3),
                luciernaga.blancoDesde(tablero, new Posicion(0, 0), Direccion.ESTE));
    }

    @Test
    public void test02ElBlancoEsLaPrimeraMontaniaOEdificio() {
        Tablero tablero = new Tablero(new String[] { "-M-E-" }, new ParserTablero());

        assertEquals(new Posicion(0, 1),
                luciernaga.blancoDesde(tablero, new Posicion(0, 0), Direccion.ESTE));
        assertEquals(new Posicion(0, 3),
                luciernaga.blancoDesde(tablero, new Posicion(0, 4), Direccion.OESTE));
    }

    @Test
    public void test03SiNadaFrenaElBlancoEsLaUltimaCasillaDeLaLinea() {
        Tablero tablero = new Tablero(new String[] { "---" }, new ParserTablero());

        assertEquals(new Posicion(0, 2),
                luciernaga.blancoDesde(tablero, new Posicion(0, 0), Direccion.ESTE));
    }

    @Test
    public void test04SiElDisparoSaleDelTableroDeInmediatoDevuelveElOrigen() {
        Tablero tablero = new Tablero(new String[] { "---" }, new ParserTablero());
        Posicion origen = new Posicion(0, 2);

        assertEquals(origen, luciernaga.blancoDesde(tablero, origen, Direccion.ESTE));
    }

    @Test
    public void test05UnaUnidadDetrasDeLaPrimeraNoEsElBlanco() {
        Tablero tablero = new Tablero(new String[] { "-----" }, new ParserTablero());
        tablero.colocarUnidad(new MechFactory().crearMechCanon(), new Posicion(0, 2));
        tablero.colocarUnidad(new MechFactory().crearMechDeCombate(), new Posicion(0, 4));

        assertEquals(new Posicion(0, 2),
                luciernaga.blancoDesde(tablero, new Posicion(0, 0), Direccion.ESTE));
    }
}