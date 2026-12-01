package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Picadura extends AtaqueCuerpoACuerpo {
    private static final int DANIO = 1;

    public Picadura() {
        super(DANIO);
    }

    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarAvispon(vek);
    }
}
