package edu.fiuba.algo3.modelo.unidad.iavek;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public interface DecisionVek {
    void aplicar(Vek vek, Tablero tablero, RegistradorDeAtaques registrador);
}
