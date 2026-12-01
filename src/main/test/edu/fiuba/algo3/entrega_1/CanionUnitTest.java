package edu.fiuba.algo3.entrega_1;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.arma.Canion;
import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class CanionUnitTest {

    @Test
    public void canionNoPuedeAtacarSuMismaPosicion() {
        Disparo disparoMock = mock(Disparo.class);
        Tablero tableroMock = mock(Tablero.class);
        Casilla casilla = mock(Casilla.class);
        Canion canion = new Canion(disparoMock);

        assertThrows(
                AtaqueInvalidoException.class,
                () -> canion.atacar(tableroMock, casilla, casilla));

        verifyNoInteractions(tableroMock);
    }

    @Test
    public void canionComienzaElDisparoEnLaCasillaSiguienteAlOrigen() {
        Disparo disparoMock = mock(Disparo.class);
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);
        Casilla primera = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(true);
        when(tableroMock.direccionEntre(origen, objetivo)).thenReturn(Direccion.ESTE);
        when(tableroMock.vecinaEn(origen, Direccion.ESTE)).thenReturn(primera);

        new Canion(disparoMock).atacar(tableroMock, origen, objetivo);

        verify(tableroMock).vecinaEn(origen, Direccion.ESTE);
        verify(primera).avanzarDisparoEnLinea(Direccion.ESTE, tableroMock, disparoMock);
    }

    @Test
    public void canionNoPuedeAtacarUnaPosicionEnDiagonal() {
        Disparo disparoMock = mock(Disparo.class);
        Tablero tableroMock = mock(Tablero.class);
        Casilla origen = mock(Casilla.class);
        Casilla objetivo = mock(Casilla.class);

        when(tableroMock.estanAlineadas(origen, objetivo)).thenReturn(false);

        assertThrows(
                AtaqueInvalidoException.class,
                () -> new Canion(disparoMock).atacar(tableroMock, origen, objetivo));

        verifyNoInteractions(disparoMock);
    }
}
