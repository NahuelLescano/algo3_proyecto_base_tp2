package edu.fiuba.algo3.modelo.partida.juego;

import  edu.fiuba.algo3.modelo.unidad.avisos.*;
import  edu.fiuba.algo3.modelo.partida.*;

public class TurnosCompletados implements CondicionDeFin, Avisos {
    private ContadorDeTurnos turnos;
    private Juego juego;

    public TurnosCompletados(ContadorDeTurnos turnos) { 
        this.turnos = turnos; 
    }

    public void vigilarPara(Juego juego) {
        this.juego = juego;
        turnos.agregarAviso(this);
    }

    public void avisar() { 
        juego.cambiarEstadoDePartida(new Victoria()); 
    }
}
