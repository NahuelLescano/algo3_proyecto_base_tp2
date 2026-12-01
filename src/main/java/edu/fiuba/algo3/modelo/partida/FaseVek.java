package edu.fiuba.algo3.modelo.partida;

import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.iavek.DecisionVek;
import edu.fiuba.algo3.modelo.unidad.iavek.IAVek;

public class FaseVek implements FaseDeTurno {

    @Override
    public void ejecutar(Juego juego) {
        Tablero tablero = juego.getTablero();
        IAVek ia = new IAVek();
        List<Vek> veksVivos = juego.getVeksVivos();

        for (Vek vek : veksVivos) {
            DecisionVek decision = ia.decidir(vek, tablero);

            if (!decision.getDestino().equals(vek.posicionEn(tablero))) {
                tablero.moverUnidad(vek, decision.getDestino());
            }

            if (decision.ataca()) {
                juego.agregarAtaqueAnunciado(
                        new AtaqueAnunciado(vek, decision.getDireccionAtaque()));
            }
        }

        juego.cambiarFase(new FaseJugador());
    }
}
