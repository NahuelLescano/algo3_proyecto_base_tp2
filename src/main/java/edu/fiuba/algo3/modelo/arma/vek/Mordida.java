package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Mordida extends AtaqueCuerpoACuerpo {
    private static final int DANIO = 2;

    public Mordida() {
        super(DANIO);
    }

    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarSaltador(vek);
    }
}
