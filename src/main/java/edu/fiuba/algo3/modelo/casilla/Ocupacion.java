package edu.fiuba.algo3.modelo.casilla;

import java.util.Optional;

import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public interface Ocupacion {
    Ocupacion ocupar(Unidad unidad);
    Ocupacion desocupar();
    Ocupacion aplicarDanio(int danio, Terreno terreno);
    Ocupacion aplicarEfectoDelTerreno(Terreno terreno);
    Optional<Unidad> obtenerUnidad();
    boolean estaOcupada();
    boolean detieneDisparo();
}
