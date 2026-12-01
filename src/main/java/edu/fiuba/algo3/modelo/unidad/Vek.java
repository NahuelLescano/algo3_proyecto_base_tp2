package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.arma.vek.AtaqueVek;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Vek extends Unidad {
    private AtaqueVek ataque;

    public Vek(int vida, int movimiento, Desplazamiento desplazamiento, AtaqueVek ataque) {
        super(vida, movimiento, desplazamiento);
        this.ataque = ataque;
    }

    public boolean puedeAtacarA(Casilla origen, Casilla objetivo, Tablero tablero) {
        return this.ataque.puedeAtacarA(origen, objetivo, tablero);
    }

    public Casilla casillaAdyacenteEn(Direccion direccion, Tablero tablero) {
        return tablero.vecinaEn(obtenerCasillaActual(), direccion);
    }

    public void ejecutarAtaque(Tablero tablero, Direccion direccion) {
        Casilla origen = obtenerCasillaActual();
        Casilla objetivo = tablero.vecinaEn(origen, direccion);
        this.ataque.atacar(tablero, origen, objetivo);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        ataque.dibujarVek(renderizador, this);
    }

    public void hundirse() {
        morir();
    }
}
