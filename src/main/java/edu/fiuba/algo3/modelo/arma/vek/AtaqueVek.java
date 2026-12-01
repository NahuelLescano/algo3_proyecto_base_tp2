package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface AtaqueVek {
    void atacar(Tablero tablero, Casilla origen, Casilla objetivo);
    boolean puedeAtacarA(Casilla origen, Casilla objetivo, Tablero tablero);
}
