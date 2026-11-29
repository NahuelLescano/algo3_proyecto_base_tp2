package edu.fiuba.algo3.entrega_3;


import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Arrays;

import edu.fiuba.algo3.modelo.estructura.*;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.partida.juego.*;
import edu.fiuba.algo3.modelo.unidad.*;



public class CondicionesDeFinUnitTest {

    @Test
    public void test01RedElectricaAgotadaSeRegistraEnLaRed() {
        RedElectrica red = mock(RedElectrica.class);
        RedElectricaAgotada condicion = new RedElectricaAgotada(red);

        condicion.vigilarPara(mock(Juego.class));

        verify(red).agregarAviso(condicion);
    }

    @Test
    public void test02RedElectricaAgotadaProvocaLaDerrota() {
        Juego juego = mock(Juego.class);
        RedElectricaAgotada condicion = new RedElectricaAgotada(mock(RedElectrica.class));
        condicion.vigilarPara(juego);

        condicion.avisar();

        verify(juego).cambiarEstadoDePartida(any(Derrota.class));
    }

    @Test
    public void test03TurnosCompletadosSeRegistraEnElContador() {
        ContadorDeTurnos turnos = mock(ContadorDeTurnos.class);
        TurnosCompletados condicion = new TurnosCompletados(turnos);

        condicion.vigilarPara(mock(Juego.class));

        verify(turnos).agregarAviso(condicion);
    }

    @Test
    public void test04TurnosCompletadosProvocaLaVictoria() {
        Juego juego = mock(Juego.class);
        TurnosCompletados condicion = new TurnosCompletados(mock(ContadorDeTurnos.class));
        condicion.vigilarPara(juego);

        condicion.avisar();

        verify(juego).cambiarEstadoDePartida(any(Victoria.class));
    }

    @Test
    public void test05MechsDestruidosSeRegistraEnCadaMech() {
        List<Mech> mechs = Arrays.asList(mock(Mech.class), mock(Mech.class), mock(Mech.class));
        MechsDestruidos condicion = new MechsDestruidos(mechs);

        condicion.vigilarPara(mock(Juego.class));

        mechs.forEach(mech -> verify(mech).agregarAviso(condicion));
    }

    @Test
    public void test06MechsDestruidosNoProvocaDerrotaSiAunQuedanMechs() {
        Juego juego = mock(Juego.class);
        MechsDestruidos condicion = new MechsDestruidos(
                Arrays.asList(mock(Mech.class), mock(Mech.class), mock(Mech.class)));
        condicion.vigilarPara(juego);

        condicion.avisar();
        condicion.avisar();

        verify(juego, never()).cambiarEstadoDePartida(any());
    }

    @Test
    public void test07MechsDestruidosProvocaDerrotaCuandoMuereElUltimo() {
        Juego juego = mock(Juego.class);
        MechsDestruidos condicion = new MechsDestruidos(
                Arrays.asList(mock(Mech.class), mock(Mech.class), mock(Mech.class)));
        condicion.vigilarPara(juego);

        condicion.avisar();
        condicion.avisar();
        condicion.avisar();

        verify(juego).cambiarEstadoDePartida(any(Derrota.class));
    }
}
