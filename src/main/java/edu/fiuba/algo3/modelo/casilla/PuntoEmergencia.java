package edu.fiuba.algo3.modelo.casilla;

import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class PuntoEmergencia {
    private Posicion posicion;
    private Vek vek;

    public PuntoEmergencia(Posicion posicion, Vek vek) {
        this.posicion = posicion;
        this.vek = vek;
    }

    public Posicion posicion() {
        return posicion;
    }

    public void resolverEmergencia(Tablero tablero, List<Vek> enJuego) {
        tablero.emergerEn(posicion, vek, enJuego);
    }
}
