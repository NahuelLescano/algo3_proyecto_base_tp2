package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface AtaqueVek {
    void atacar(Tablero tablero, Posicion origen, Posicion objetivo);
    void dibujarVek(RenderizadorCasilla renderizador, Vek vek);
}
