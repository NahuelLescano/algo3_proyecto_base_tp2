package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.unidad.Vek;

public class FaseVek implements FaseDeTurno {
    @Override
    public String obtenerNombre(){
        return "Fase Vek";
    }

    @Override
    public void ejecutar(Juego juego) {
        for (Vek vek : juego.getVeksVivos()) {
            juego.hacerActuar(vek);
        }
        juego.cambiarFase(new FaseJugador());
    }

    
}
