package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Montania extends Obstaculo {
    private static final char SIMBOLO = 'M';

    @Override
    public Terreno recibirImpacto(int danio) {
        return this;
    }

    @Override
    public char obtenerSimbolo() {
        return SIMBOLO;
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        renderizador.dibujarMontana();
    }

    @Override
    public void avanzarDisparoEnLinea(Casilla actual, Direccion direccion, Tablero tablero, Disparo disparo) {
        disparo.impactarEn(actual);
    }
}
