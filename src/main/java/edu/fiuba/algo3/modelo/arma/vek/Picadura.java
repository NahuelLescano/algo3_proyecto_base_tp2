package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Picadura implements AtaqueVek {

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!origen.esAdyacenteA(objetivo)) throw new AtaqueInvalidoException("Ataque invalido");
        if (objetivo.getFila() > 8 || objetivo.getColumna() > 8)  {
            throw new AccionInvalidaException("Casilla fuera del tablero");
        }
        tablero.daniarEn(objetivo, 1);
    }
    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarAvispon(vek);
    }
}
