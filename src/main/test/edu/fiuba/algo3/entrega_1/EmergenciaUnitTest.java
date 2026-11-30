package edu.fiuba.algo3.entrega_1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import edu.fiuba.algo3.modelo.casilla.*;
import edu.fiuba.algo3.modelo.unidad.*;
import edu.fiuba.algo3.modelo.tablero.*;

import java.util.List;
import java.util.ArrayList;

public class EmergenciaUnitTest {

    @Test
    public void test01CasillaVaciaOcupaYDaDeAltaAlVek() {
        CasillaVacia estado = new CasillaVacia();
        CasillaDelTablero casilla = mock(CasillaDelTablero.class);
        Vek vek = mock(Vek.class);
        List<Vek> enJuego = new ArrayList<>();

        estado.recibirEmergencia(vek, casilla, enJuego);

        verify(casilla).ocupar(vek);
        assertTrue(enJuego.contains(vek));
    }

    @Test
    public void test02CasillaOcupadaBloqueaLaEmergenciaYDaniaALaUnidad() {
        Unidad ocupante = mock(Unidad.class);
        CasillaOcupada estado = new CasillaOcupada(ocupante);
        List<Vek> enJuego = new ArrayList<>();

        estado.recibirEmergencia(mock(Vek.class), mock(CasillaDelTablero.class), enJuego);

        verify(ocupante).recibirDanio(1);
        assertTrue(enJuego.isEmpty());
    }

    @Test
    public void test03EmergerEnUnaCasillaLibreAgregaAlVek() {
        Tablero tablero = new Tablero(new String[] { "-" }, new ParserTablero());
        Vek vek = mock(Vek.class);
        List<Vek> enJuego = new ArrayList<>();

        tablero.emergerEn(new Posicion(0, 0), vek, enJuego);

        assertEquals(1, enJuego.size());
    }

    @Test
    public void test04EmergerEnUnaCasillaOcupadaDaniaAlOcupanteYNoAgregaAlVek() {
        Tablero tablero = new Tablero(new String[] { "-" }, new ParserTablero());
        Unidad ocupante = mock(Unidad.class);
        tablero.colocarUnidad(ocupante, new Posicion(0, 0));
        List<Vek> enJuego = new ArrayList<>();

        tablero.emergerEn(new Posicion(0, 0), mock(Vek.class), enJuego);

        verify(ocupante).recibirDanio(1);
        assertTrue(enJuego.isEmpty());
    }

    @Test
    public void test05PuntoEmergenciaDelegaEnElTablero() {
        Tablero tablero = mock(Tablero.class);
        Vek vek = mock(Vek.class);
        Posicion posicion = new Posicion(2, 3);
        List<Vek> enJuego = new ArrayList<>();

        new PuntoEmergencia(posicion, vek).resolverEmergencia(tablero, enJuego);

        verify(tablero).emergerEn(posicion, vek, enJuego);
    }
}
