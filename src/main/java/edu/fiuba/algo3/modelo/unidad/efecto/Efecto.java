package edu.fiuba.algo3.modelo.unidad.efecto;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public interface Efecto {
    void aplicarEfecto(Unidad unidad);
    void postImpacto(Casilla casilla, Direccion direccion, Tablero tablero);
}
