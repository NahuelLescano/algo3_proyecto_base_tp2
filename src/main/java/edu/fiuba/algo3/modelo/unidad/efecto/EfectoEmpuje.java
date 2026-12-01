package edu.fiuba.algo3.modelo.unidad.efecto;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public class EfectoEmpuje implements Efecto {

    @Override
    public void aplicarEfecto(Unidad unidad) {
    }

    @Override
    public void postImpacto(Casilla casilla, Direccion direccion, Tablero tablero) {
        Casilla destino = tablero.vecinaEn(casilla, direccion);
        casilla.empujarHacia(destino);
    }

}
