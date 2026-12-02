package edu.fiuba.algo3.modelo.unidad.iavek;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class DecisionSinAccion implements DecisionVek {

    @Override
    public void aplicar(Vek vek, Tablero tablero, RegistradorDeAtaques registrador) {
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DecisionSinAccion;
    }
}
