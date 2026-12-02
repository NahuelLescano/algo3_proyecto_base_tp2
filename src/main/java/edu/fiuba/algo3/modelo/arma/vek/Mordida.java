package edu.fiuba.algo3.modelo.arma.vek;

import java.util.Collections;
import java.util.List;

import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Mordida implements AtaqueVek {

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!origen.esAdyacenteA(objetivo)) throw new AtaqueInvalidoException("Ataque invalido");
        if (objetivo.getFila() > 8 || objetivo.getColumna() > 8) {
            throw new AccionInvalidaException("Casilla fuera del tablero");
        }
        tablero.daniarEn(objetivo, 2);
    }

    @Override
    public List<Posicion> posicionesAfectadas(Tablero tablero, Posicion origen, Direccion direccion) {
        Posicion destino = origen.desplazar(direccion);
        if (tablero.buscarCasilla(destino) == CasillaInexistente.INSTANCIA) {
            return Collections.emptyList();
        }
        return Collections.singletonList(destino);
    }

    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarSaltador(vek);
    }

    @Override
    public Posicion blancoDesde(Tablero tablero, Posicion origen, Direccion direccion){
        return origen.desplazar(direccion);
    }
}
