package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public interface Arma {
    void atacar(Tablero tablero, Casilla origen, Casilla objetivo);
}
