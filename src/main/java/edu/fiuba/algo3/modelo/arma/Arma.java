package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface Arma {

    void atacar(Tablero tablero, Posicion origen, Posicion objetivo);

    void dibujarMech(RenderizadorCasilla renderizador, Mech mech);

}
