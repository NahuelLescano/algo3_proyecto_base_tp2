package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;

public interface ManejadorClickCasilla {
    void clickEnCasillaVacia(Casilla casilla);
    void clickEnMech(Mech mech, Casilla casilla);
    void clickEnVek(Vek vek, Casilla casilla);
}