package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

import java.util.List;

public interface AtaqueVek {
    void atacar(Tablero tablero, Posicion origen, Posicion objetivo);
    void dibujarVek(RenderizadorCasilla renderizador, Vek vek);
    List<Posicion> posicionesAfectadas(Tablero tablero, Posicion origen, Direccion direccion);
    Posicion blancoDesde(Tablero tablero, Posicion origen, Direccion direccion);
}
