package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface AtaqueVek {
    void dibujarVek(RenderizadorCasilla renderizador, Vek vek);
    void atacar(Tablero tablero, Casilla origen, Casilla objetivo);
    boolean puedeAtacarA(Casilla origen, Casilla objetivo, Tablero tablero);
}
