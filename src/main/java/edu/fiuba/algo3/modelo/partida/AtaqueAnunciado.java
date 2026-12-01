package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class AtaqueAnunciado {
    private Vek vek;
    private Direccion direccion;

    public AtaqueAnunciado(Vek vek, Direccion direccion) {
        this.vek = vek;
        this.direccion = direccion;
    }

    public void ejecutar(Tablero tablero) {
        if (!vek.estaVivo()) {
            return;
        }

        vek.ejecutarAtaque(tablero, direccion);
    }

    public Casilla obtenerCasillaObjetivo(Tablero tablero) {
        return vek.casillaAdyacenteEn(this.direccion, tablero);
    }
}
