package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;
import edu.fiuba.algo3.modelo.unidad.iavek.IAVek;
import edu.fiuba.algo3.modelo.unidad.iavek.RegistradorDeAtaques;

public class IAVekTest {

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
    public void priorizaAtacarUnEdificioAntesQueAUnMech() {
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
        Mech mech = new MechFactory().crearMechDeCombate();
        tablero.colocarUnidad(vek, new Posicion(0, 2));
        tablero.colocarUnidad(mech, new Posicion(0, 3));
        RegistradorDeAtaques registrador = mock(RegistradorDeAtaques.class);

        new IAVek().decidir(vek, tablero).aplicar(vek, tablero, registrador);

        assertEquals(new Posicion(0, 1), vek.posicionEn(tablero));
        verify(registrador).registrarAtaque(vek, Direccion.OESTE);
    }

    @Test
    public void sinEdificiosNiMechsPermaneceEnSuLugarSinAtacar() {
        Tablero tablero = tablero(VACIO);
        Vek vek = new VekFactory().crearSaltador();
        Posicion inicial = new Posicion(4, 4);
        tablero.colocarUnidad(vek, inicial);
        RegistradorDeAtaques registrador = mock(RegistradorDeAtaques.class);

        new IAVek().decidir(vek, tablero).aplicar(vek, tablero, registrador);

        assertEquals(inicial, vek.posicionEn(tablero));
        verifyNoInteractions(registrador);
    }

    @Test
    public void luciernagaAtacaEdificioALaDistanciaEnLineaRecta() {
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
        Vek luciernaga = new VekFactory().crearLuciernaga();
        tablero.colocarUnidad(luciernaga, new Posicion(0, 6));
        RegistradorDeAtaques registrador = mock(RegistradorDeAtaques.class);

        new IAVek().decidir(luciernaga, tablero).aplicar(luciernaga, tablero, registrador);

        verify(registrador).registrarAtaque(luciernaga, Direccion.OESTE);
    }

    @Test
    public void vekEncerradoAtacaEdificioAdyacenteSinMoverse() {
        String[] mapa = {
                "ME------",
                "M-M-----",
                "-M------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = tablero(mapa);
        Vek vek = new VekFactory().crearSaltador();
        Posicion inicial = new Posicion(1, 1);
        tablero.colocarUnidad(vek, inicial);
        RegistradorDeAtaques registrador = mock(RegistradorDeAtaques.class);

        new IAVek().decidir(vek, tablero).aplicar(vek, tablero, registrador);

        assertEquals(inicial, vek.posicionEn(tablero));
        verify(registrador).registrarAtaque(vek, Direccion.NORTE);
    }

    @Test
    public void vekEncerradoSinObjetivosPermaneceEnSuLugar() {
        String[] mapa = {
                "-M------",
                "M-M-----",
                "-M------",
                "--------",
                "--------",
                "--------",
                "--------",
                "-------E"
        };
        Tablero tablero = tablero(mapa);
        Vek vek = new VekFactory().crearSaltador();
        Posicion inicial = new Posicion(1, 1);
        tablero.colocarUnidad(vek, inicial);
        RegistradorDeAtaques registrador = mock(RegistradorDeAtaques.class);

        new IAVek().decidir(vek, tablero).aplicar(vek, tablero, registrador);

        assertEquals(inicial, vek.posicionEn(tablero));
        verifyNoInteractions(registrador);
    }
}
