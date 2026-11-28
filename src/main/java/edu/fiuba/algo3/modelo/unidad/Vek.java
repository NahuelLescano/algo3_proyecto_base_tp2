package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.vek.AtaqueVek;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class Vek extends Unidad {
    private AtaqueVek ataque;

    public Vek(int vida, int movimiento, Desplazamiento desplazamiento, AtaqueVek ataque) {
        super(vida, movimiento, desplazamiento);
        this.ataque = ataque;
    }

    public void ejecutarAtaque(Tablero tablero, Posicion origen, Posicion objetivo) {
        this.ataque.atacar(tablero, origen, objetivo);
    }

    public boolean puedeAtacarA(Posicion origen, Posicion objetivo, Tablero tablero) {
        return this.ataque.puedeAtacarA(origen, objetivo, tablero);
    }

    @Override
    public void hundirse() {
        morir();
    }
}
