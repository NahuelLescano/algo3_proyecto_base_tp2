package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.Objects;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class DecisionConAtaque implements DecisionVek {
    private Posicion destino;
    private Direccion direccion;

    public DecisionConAtaque(Posicion destino, Direccion direccion) {
        this.destino   = destino;
        this.direccion = direccion;
    }

    @Override
    public void aplicar(Vek vek, Tablero tablero, RegistradorDeAtaques registrador) {
        if (!this.destino.equals(vek.posicionEn(tablero))) {
            tablero.moverUnidad(vek, destino);
        }
        registrador.registrarAtaque(vek, direccion);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DecisionConAtaque))return false;
        DecisionConAtaque that = (DecisionConAtaque) o;
        return Objects.equals(destino, that.destino) && direccion == that.direccion;
    }
}
