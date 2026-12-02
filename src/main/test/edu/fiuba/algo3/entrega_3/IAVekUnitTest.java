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

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;
import edu.fiuba.algo3.modelo.unidad.ia.*;
import edu.fiuba.algo3.modelo.partida.*;

public class IAVekUnitTest {

    private Tablero tablero;
    private Juego juego;
    private Vek vek;
    private Objetivo objetivo;
    private ReglaDeComportamiento siguiente;

    @BeforeEach
    public void preparar() {
        tablero = mock(Tablero.class);
        juego = mock(Juego.class);
        vek = mock(Vek.class);
        objetivo = mock(Objetivo.class);
        siguiente = mock(ReglaDeComportamiento.class);
        when(juego.getTablero()).thenReturn(tablero);
        when(objetivo.posicionesEn(tablero)).thenReturn(Arrays.asList(new Posicion(2, 2)));
    }

    @Test
    public void test01AtacaDesdeLaPrimeraCasillaDesdeLaQueAlcanzaAlObjetivo() {
        when(vek.posiblesDestinos(tablero))
                .thenReturn(Arrays.asList(new Posicion(2, 3), new Posicion(3, 2)));
        when(vek.blancoDesde(tablero, new Posicion(2, 3), Direccion.OESTE)).thenReturn(new Posicion(2, 2));
        when(vek.blancoDesde(tablero, new Posicion(3, 2), Direccion.NORTE)).thenReturn(new Posicion(2, 2));

        new ReglaAtacar(objetivo, siguiente).resolver(vek, juego);

        verify(vek).desplazarseA(tablero, new Posicion(2, 3));
        verify(juego).agregarAtaqueAnunciado(any(AtaqueAnunciado.class));
        verifyNoInteractions(siguiente);
    }

    @Test
    public void test02SiNoAlcanzaANadiePasaALaReglaSiguiente() {
        when(vek.posiblesDestinos(tablero)).thenReturn(Arrays.asList(new Posicion(4, 4)));

        new ReglaAtacar(objetivo, siguiente).resolver(vek, juego);

        verify(siguiente).resolver(vek, juego);
        verify(vek, never()).desplazarseA(any(), any());
        verify(juego, never()).agregarAtaqueAnunciado(any());
    }

    @Test
    public void test03AcercarseVaALaCasillaAlcanzableMasCercanaDelEdificio() {
        when(tablero.edificioMasCercanoA(new Posicion(4, 4))).thenReturn(new Posicion(2, 2));
        when(vek.posicion()).thenReturn(new Posicion(4, 4));
        when(vek.posiblesDestinos(tablero)).thenReturn(Arrays.asList(
                new Posicion(2, 4), new Posicion(3, 3), new Posicion(4, 4)));

        new ReglaAcercarse().resolver(vek, juego);

        verify(vek).desplazarseA(tablero, new Posicion(2, 4));   // empate con (3,3): menor fila
        verify(juego, never()).agregarAtaqueAnunciado(any());
    }

    @Test
    public void test04AcercarseSinMejoraSeQuedaDondeEsta() {
        when(tablero.edificioMasCercanoA(new Posicion(0, 0))).thenReturn(new Posicion(0, 1));
        when(vek.posicion()).thenReturn(new Posicion(0, 0));
        when(vek.posiblesDestinos(tablero)).thenReturn(Arrays.asList(new Posicion(0, 0)));

        new ReglaAcercarse().resolver(vek, juego);

        verify(vek).desplazarseA(tablero, new Posicion(0, 0));
    }
}