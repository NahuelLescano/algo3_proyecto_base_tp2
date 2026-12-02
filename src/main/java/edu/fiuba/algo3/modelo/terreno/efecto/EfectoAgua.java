package edu.fiuba.algo3.modelo.terreno.efecto;

import edu.fiuba.algo3.modelo.unidad.Unidad;

public class EfectoAgua implements Efecto {
    @Override public void afectarTerrestre(Unidad unidad) { unidad.hundirse(); }
    @Override public void afectarVolador(Unidad unidad)   { }
}