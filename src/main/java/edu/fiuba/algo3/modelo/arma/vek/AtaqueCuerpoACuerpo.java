package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public abstract class AtaqueCuerpoACuerpo implements AtaqueVek {
    private int danio;

    public AtaqueCuerpoACuerpo(int danio) {
        this.danio = danio;
    }

    @Override
    public void atacar(Tablero tablero, Casilla origen, Casilla objetivo) {
        if (!this.puedeAtacarA(origen, objetivo, tablero)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }
        objetivo.recibirImpacto(this.danio);
    }

    @Override
    public boolean puedeAtacarA(Casilla origen, Casilla objetivo, Tablero tablero) {
        return tablero.sonAdyacentes(origen, objetivo);
    }
}
