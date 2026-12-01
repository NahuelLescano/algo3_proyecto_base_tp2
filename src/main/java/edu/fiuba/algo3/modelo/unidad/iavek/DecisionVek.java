package edu.fiuba.algo3.modelo.unidad.iavek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;

public class DecisionVek {

    private final Posicion destino;
    private final Direccion direccionAtaque;

    public DecisionVek(Posicion destino, Direccion direccionAtaque) {
        this.destino = destino;
        this.direccionAtaque = direccionAtaque;
    }

    public static DecisionVek sinAtaque(Posicion destino) {
        return new DecisionVek(destino, null);
    }

    public Posicion getDestino() {
        return destino;
    }

    public Direccion getDireccionAtaque() {
        return direccionAtaque;
    }

    public boolean ataca() {
        return direccionAtaque != null;
    }

    public Posicion getCasillaObjetivo() {
        return ataca() ? destino.desplazar(direccionAtaque) : null;
    }
}
