package edu.fiuba.algo3.entrega_3;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.*;

public class FasesUnitTest {

    @Test
    public void test01ResolucionEjecutaLosAtaquesEnOrdenYPasaAEmergencia() {
        Juego juego = mock(Juego.class);
        Tablero tablero = mock(Tablero.class);
        AtaqueAnunciado primero = mock(AtaqueAnunciado.class);
        AtaqueAnunciado segundo = mock(AtaqueAnunciado.class);
        List<String> secuencia = new ArrayList<>();

        when(juego.getTablero()).thenReturn(tablero);
        when(juego.getAtaquesAnunciados()).thenReturn(Arrays.asList(primero, segundo));
        doAnswer(inv -> {
            secuencia.add("primero");
            return null;
        }).when(primero).ejecutar(tablero);
        doAnswer(inv -> {
            secuencia.add("segundo");
            return null;
        }).when(segundo).ejecutar(tablero);

        new FaseResolucion().ejecutar(juego);

        assertEquals(Arrays.asList("primero", "segundo"), secuencia);
        verify(primero).ejecutar(tablero);
        verify(segundo).ejecutar(tablero);
        verify(juego).limpiarAtaquesAnunciados();
        verify(juego).cambiarFase(any(FaseEmergencia.class));
    }

    @Test
    public void test02EmergenciaResuelveLosPuntosAvanzaElTurnoYPasaALaFaseVek() {
        Juego juego = mock(Juego.class);
        Tablero tablero = mock(Tablero.class);
        PuntoEmergencia punto = mock(PuntoEmergencia.class);
        Vek vek = mock(Vek.class);
        when(juego.getTablero()).thenReturn(tablero);
        when(juego.getPuntosEmergencia()).thenReturn(Arrays.asList(punto));
        when(punto.getVek()).thenReturn(vek);

        new FaseEmergencia().ejecutar(juego);

        verify(punto).resolverEmergencia(tablero);
        verify(juego).agregarVek(vek);
        verify(juego).limpiarPuntosEmergencia();
        verify(juego).avanzarTurno();
        verify(juego).cambiarFase(any(FaseVek.class));
    }
}