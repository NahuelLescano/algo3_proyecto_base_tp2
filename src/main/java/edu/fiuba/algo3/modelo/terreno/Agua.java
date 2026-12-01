package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.Destino;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.efecto.EfectoAgua;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Agua extends TerrenoTransitable {
    private static final char SIMBOLO = 'A';

    @Override
    public void recibir(Unidad unidad, Destino casilla) {
        casilla.alojar(unidad);
        unidad.sufrir(new EfectoAgua());
    }

    @Override
    public char obtenerSimbolo() {
        return SIMBOLO;
    }

    @Override
    public void avanzarDisparoEnLinea(Casilla actual, Direccion direccion, Tablero tablero, Disparo disparo) {
        tablero.vecinaEn(actual, direccion).avanzarDisparoEnLinea(direccion, tablero, disparo);
    }

    @Override
    public boolean esHostilParaTerrestre() {
        return true;
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        renderizador.dibujarAgua();
    }
}
