package edu.fiuba.algo3.entrega_3;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;


import java.util.Random;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;

import edu.fiuba.algo3.modelo.partida.Derrota;
import edu.fiuba.algo3.modelo.partida.FaseDeTurno;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.ContadorDeTurnos;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.unidad.ia.*;


public class JuegoUnitTest {

    private Tablero tablero;
    private RedElectrica red;
    private Random random;
    private ContadorDeTurnos turnos;
    private List<Mech> mechs;
    private ReglaDeComportamiento ia;

    @BeforeEach
    public void preparar() {
        tablero = mock(Tablero.class);
        red = mock(RedElectrica.class);
        random = mock(Random.class);
        turnos = mock(ContadorDeTurnos.class);
        mechs = Arrays.asList(mock(Mech.class), mock(Mech.class), mock(Mech.class));
        ia = mock(ReglaDeComportamiento.class);
    }

    private Juego crearJuego(List<CondicionDeFin> condiciones) {
        return new Juego(tablero, red, mechs, condiciones, turnos, ia, random);
    }

    @Test
    public void test01ElJuegoUbicaCadaMechEnUnSueloLibre() {
        Posicion p1 = new Posicion(0, 0);
        Posicion p2 = new Posicion(1, 1);
        Posicion p3 = new Posicion(2, 2);
        when(tablero.sueloLibreAlAzar(random)).thenReturn(p1, p2, p3);

        crearJuego(Collections.emptyList());

        verify(tablero).colocarUnidad(mechs.get(0), p1);
        verify(tablero).colocarUnidad(mechs.get(1), p2);
        verify(tablero).colocarUnidad(mechs.get(2), p3);
    }

    @Test
    public void test02ElJuegoRegistraLaRedComoObservadorDeEdificios() {
        crearJuego(Collections.emptyList());

        verify(tablero).registrarObservadorEnEdificios(red);
    }

    @Test
    public void test03ElJuegoHaceQueCadaCondicionLoVigile() {
        CondicionDeFin c1 = mock(CondicionDeFin.class);
        CondicionDeFin c2 = mock(CondicionDeFin.class);

        Juego juego = crearJuego(Arrays.asList(c1, c2));

        verify(c1).vigilarPara(juego);
        verify(c2).vigilarPara(juego);
    }

    @Test
    public void test04ElJuegoEjecutaLaFaseActualMientrasEstaEnCurso() {
        Juego juego = crearJuego(Collections.emptyList());
        FaseDeTurno fase = mock(FaseDeTurno.class);
        juego.cambiarFase(fase);

        juego.ejecutarFaseActual();

        verify(fase).ejecutar(juego);
    }

    @Test
    public void test05TerminadaLaPartidaNoSeEjecutanMasFases() {
        Juego juego = crearJuego(Collections.emptyList());
        FaseDeTurno fase = mock(FaseDeTurno.class);
        juego.cambiarFase(fase);
        juego.cambiarEstadoDePartida(new Derrota());

        juego.ejecutarFaseActual();

        verifyNoInteractions(fase);
    }

    @Test
    public void test06ReiniciarTurnosReiniciaATodosLosMechs() {
        Juego juego = crearJuego(Collections.emptyList());

        juego.reiniciarTurnosDeMechs();

        mechs.forEach(mech -> verify(mech).reiniciarTurno());
    }
}
