package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.arma.Punio;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class PunioUnitTest {

    @Test
    public void punioDaniaDosPuntosDeVidaAlObjetivo() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);
        Casilla destino = mock(Casilla.class);

        when(tableroMock.sonAdyacentes(origen, objetivo)).thenReturn(true);
        when(tableroMock.direccionEntre(origen, objetivo)).thenReturn(Direccion.ESTE);
        when(tableroMock.vecinaEn(objetivo, Direccion.ESTE)).thenReturn(destino);

        new Punio().atacar(tableroMock, origen, objetivo);

        verify(objetivo).recibirImpacto(2);
    }

    @Test
    public void punioEmpujaAlObjetivoEnLaDireccionDelAtaque() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);
        Casilla destino = mock(Casilla.class);

        when(tableroMock.sonAdyacentes(origen, objetivo)).thenReturn(true);
        when(tableroMock.direccionEntre(origen, objetivo)).thenReturn(Direccion.ESTE);
        when(tableroMock.vecinaEn(objetivo, Direccion.ESTE)).thenReturn(destino);

        new Punio().atacar(tableroMock, origen, objetivo);

        verify(objetivo).empujarHacia(destino);
    }

    @Test
    public void punioNoPuedeAtacarUnaCasillaNoAdyacente() {
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);

        when(tableroMock.sonAdyacentes(origen, objetivo)).thenReturn(false);

        assertThrows(
                AtaqueInvalidoException.class,
                () -> new Punio().atacar(tableroMock, origen, objetivo));

        verifyNoInteractions(objetivo);
    }
}
