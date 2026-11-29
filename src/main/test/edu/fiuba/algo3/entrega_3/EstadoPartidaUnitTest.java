package edu.fiuba.algo3.entrega_3;

import org.junit.jupiter.api.Test;
import static org.junit.Assert.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import edu.fiuba.algo3.modelo.partida.Derrota;
import edu.fiuba.algo3.modelo.partida.EnCurso;
import edu.fiuba.algo3.modelo.partida.EstadoPartida;
import edu.fiuba.algo3.modelo.partida.FaseDeTurno;
import edu.fiuba.algo3.modelo.partida.FaseResolucion;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.partida.Victoria;


public class EstadoPartidaUnitTest {

    @Test
    public void test01EnCursoEjecutaLaFase() {
        FaseDeTurno fase = mock(FaseDeTurno.class);
        Juego juego = mock(Juego.class);

        new EnCurso().ejecutar(fase, juego);

        verify(fase).ejecutar(juego);
    }

    @Test
    public void test02VictoriaYDerrotaNoEjecutanLaFase() {
        FaseDeTurno fase = mock(FaseDeTurno.class);
        Juego juego = mock(Juego.class);

        new Victoria().ejecutar(fase, juego);
        new Derrota().ejecutar(fase, juego);

        verifyNoInteractions(fase);
    }

    @Test
    public void test03EnCursoAceptaElCambioDeEstado() {
        EstadoPartida derrota = new Derrota();

        assertSame(derrota, new EnCurso().cambiarA(derrota));
    }

    @Test
    public void test04UnaVictoriaNoPuedeSerPisadaPorUnaDerrota() {
        EstadoPartida victoria = new Victoria();

        assertSame(victoria, victoria.cambiarA(new Derrota()));
    }

    @Test
    public void test05UnaDerrotaNoPuedeSerPisadaPorUnaVictoria() {
        EstadoPartida derrota = new Derrota();

        assertSame(derrota, derrota.cambiarA(new Victoria()));
    }

    @Test
    public void test06EnCursoAlFinalizarLaFaseJugadorPasaAResolucionYLaEjecuta() {
        Juego juego = mock(Juego.class);

        new EnCurso().finalizarFaseJugador(juego);

        verify(juego).cambiarFase(any(FaseResolucion.class));
        verify(juego).ejecutarFaseActual();
    }

    @Test
    public void test07UnaPartidaTerminadaIgnoraFinalizarFaseJugador() {
        Juego juego = mock(Juego.class);

        new Victoria().finalizarFaseJugador(juego);
        new Derrota().finalizarFaseJugador(juego);

        verifyNoInteractions(juego);
    }
}
