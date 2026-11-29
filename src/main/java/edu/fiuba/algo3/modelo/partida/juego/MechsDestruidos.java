package edu.fiuba.algo3.modelo.partida.juego;

import  edu.fiuba.algo3.modelo.unidad.avisos.*;
import  edu.fiuba.algo3.modelo.partida.*;
import  edu.fiuba.algo3.modelo.unidad.*;

import java.util.List;

public class MechsDestruidos implements CondicionDeFin, Avisos {
    private List<Mech> mechs;
    private Juego juego;
    private int restantes;

    public MechsDestruidos(List<Mech> mechs) { 
        this.mechs = mechs; 
    }

    public void vigilarPara(Juego juego) {
        this.juego = juego;
        this.restantes = mechs.size();
        mechs.forEach(mech -> mech.agregarAviso(this));
    }

    public void avisar() { 
        restantes --;
        if (restantes == 0){
            juego.cambiarEstadoDePartida(new Derrota()); 
        }
    }
}
