package edu.fiuba.algo3.modelo.partida;

import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.iavek.DecisionVek;
import edu.fiuba.algo3.modelo.unidad.iavek.IAVek;

public class FaseVek implements FaseDeTurno {
    private final IAVek ia;

    public FaseVek() {
        this(new IAVek());
    }

    public FaseVek(IAVek ia) {
        this.ia = ia;
    }

    @Override
    public void ejecutar(Juego juego) {
        Tablero tablero = juego.getTablero();

        for (Vek vek : juego.getVeksVivos()) {
            DecisionVek decision = ia.decidir(vek, tablero);
            decision.aplicar(vek, tablero, juego);
        }

        juego.cambiarFase(new FaseJugador());
    }
}
