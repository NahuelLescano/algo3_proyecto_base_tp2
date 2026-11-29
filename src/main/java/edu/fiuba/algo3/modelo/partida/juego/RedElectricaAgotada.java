package edu.fiuba.algo3.modelo.partida.juego;

import  edu.fiuba.algo3.modelo.unidad.avisos.*;
import  edu.fiuba.algo3.modelo.partida.*;
import  edu.fiuba.algo3.modelo.estructura.*;


public class RedElectricaAgotada implements CondicionDeFin, Avisos {
    private RedElectrica red;
    private Juego juego;

    public RedElectricaAgotada(RedElectrica red) { 
        this.red = red; 
    }

    public void vigilarPara(Juego juego) {
        this.juego = juego;
        red.agregarAviso(this);
    }

    public void avisar() { 
        juego.cambiarEstadoDePartida(new Derrota()); 
    }
}
