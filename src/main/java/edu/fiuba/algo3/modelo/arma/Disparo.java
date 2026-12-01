package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.efecto.Efecto;

public class Disparo {
    private int danio;
    private Efecto efecto;

    public Disparo(int danio, Efecto efecto) {
        this.danio = danio;
        this.efecto = efecto;
    }

    public void impactarA(Unidad unidad) {
        unidad.recibirDanio(danio);   
        efecto.aplicarEfecto(unidad);     
    }

    // TODO: es necesario?
    // public int danio() {
    //     return danio;
    // }

    public void impactarEn(Casilla casilla) {
        casilla.recibirImpacto(this.danio);
    }

    public void resolverPostImpacto(Casilla casilla, Direccion direccion, Tablero tablero) {
        efecto.postImpacto(casilla, direccion, tablero);
    }
}
