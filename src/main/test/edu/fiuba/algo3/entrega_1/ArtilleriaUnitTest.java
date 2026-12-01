package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.EnumMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.arma.Artilleria;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class ArtilleriaUnitTest {

    @Test
    public void artilleriaDaniaLaCasillaObjetivo() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);
        Casilla vecina = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(true);
        when(tableroMock.estaADistanciaMinima(origen, objetivo, 2)).thenReturn(true);
        when(tableroMock.vecinaEn(any(), any())).thenReturn(vecina);

        new Artilleria().atacar(tableroMock, origen, objetivo);

        verify(objetivo).recibirImpacto(1);
    }

    @Test
    public void artilleriaEmpujaLasCuatroCasillasAdyacentes() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(true);
        when(tableroMock.estaADistanciaMinima(origen, objetivo, 2)).thenReturn(true);

        Map<Direccion, Casilla> vecinas = new EnumMap<>(Direccion.class);
        Map<Direccion, Casilla> destinos = new EnumMap<>(Direccion.class);
        for (Direccion dir : Direccion.values()) {
            Casilla vecina = mock(Casilla.class);
            Casilla destino = mock(Casilla.class);
            vecinas.put(dir, vecina);
            destinos.put(dir, destino);
            when(tableroMock.vecinaEn(objetivo, dir)).thenReturn(vecina);
            when(tableroMock.vecinaEn(vecina, dir)).thenReturn(destino);
        }

        new Artilleria().atacar(tableroMock, origen, objetivo);

        for (Direccion dir : Direccion.values()) {
            verify(vecinas.get(dir)).empujarHacia(destinos.get(dir));
        }
    }

    @Test
    public void artilleriaNoPuedeAtacarUnObjetivoDemasiadoCercano() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(true);
        when(tableroMock.estaADistanciaMinima(origen, objetivo, 2)).thenReturn(false);

        assertThrows(
                AtaqueInvalidoException.class,
                () -> new Artilleria().atacar(tableroMock, origen, objetivo));

        verifyNoInteractions(objetivo);
    }

    @Test
    public void artilleriaNoPuedeAtacarEnDiagonal() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(false);

        assertThrows(
                AtaqueInvalidoException.class,
                () -> new Artilleria().atacar(tableroMock, origen, objetivo));

        verifyNoInteractions(objetivo);
    }
}
