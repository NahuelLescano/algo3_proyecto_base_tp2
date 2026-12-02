package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.Optional;

import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public interface ReglaDeComportamiento {
    Optional<DecisionVek> ejecutar(Vek vek, Tablero tablero);
}
