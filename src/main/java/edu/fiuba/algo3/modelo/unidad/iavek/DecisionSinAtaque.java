package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.Objects;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class DecisionSinAtaque implements DecisionVek {
    private Posicion destino;

    public DecisionSinAtaque(Posicion destino) {
        this.destino = destino;
    }

    @Override
    public void aplicar(Vek vek, Tablero tablero, RegistradorDeAtaques registrador) {
        if (!destino.equals(vek.posicionEn(tablero))) {
            tablero.moverUnidad(vek, destino);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DecisionSinAtaque)) return false;
        DecisionSinAtaque that = (DecisionSinAtaque)o;
        return Objects.equals(destino, that.destino);
    }
}
