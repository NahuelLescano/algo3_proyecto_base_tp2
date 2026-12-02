package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

import java.util.List;

public interface Arma {

    void atacar(Tablero tablero, Posicion origen, Posicion objetivo);

    void dibujarMech(RenderizadorCasilla renderizador, Mech mech);

    List<Casilla> objetivosValidos(Tablero tablero, Posicion origen);



}
