package edu.fiuba.algo3.modelo.unidad;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.vek.AtaqueVek;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Vek extends Unidad {
    private final int movimiento;
    private final AtaqueVek ataque;
    

    protected Vek(int vida, int movimiento, Desplazamiento desplazamiento, AtaqueVek ataque) {
        super(vida);
        this.movimiento = movimiento;
        this.ataque = ataque;
        asignarDesplazamiento(desplazamiento);
    
    }

    public int getMovimiento() {
        return movimiento;
    }

    public void ejecutarAtaque(Tablero tablero, Posicion origen, Posicion objetivo) {
        this.ataque.atacar(tablero, origen, objetivo);
    }

    public List<Posicion> obtenerPosicionesAfectadas(Tablero tablero, Direccion direccion) {
        return this.ataque.posicionesAfectadas(tablero, this.posicion(), direccion);
    }

    @Override
    public void hundirse() {
        morir();
    }

    @Override
    public void alSerClickeada(Casilla casilla, ManejadorClickCasilla manejador) {
        manejador.clickEnVek(this, casilla);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        ataque.dibujarVek(renderizador, this);
    }
    public List<Posicion> posiblesDestinos(Tablero tablero) {
        return desplazamiento.destinosPara(tablero, posicion(), movimiento);
    }

    public Posicion blancoDesde(Tablero tablero, Posicion origen, Direccion direccion) {
        return ataque.blancoDesde(tablero, origen, direccion);
    }

    public void desplazarseA(Tablero tablero, Posicion destino) {
        if (!destino.equals(posicion())) {
            tablero.moverUnidad(this, destino);
        }
    }
}