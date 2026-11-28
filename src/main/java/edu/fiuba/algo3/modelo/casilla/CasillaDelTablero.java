package edu.fiuba.algo3.modelo.casilla;

import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public class CasillaDelTablero implements Casilla {
    private Posicion posicion;
    private Terreno terreno;
    private EstadoCasilla estado;

    public CasillaDelTablero() {
        this.estado = new CasillaVacia();
    }

    public CasillaDelTablero(Terreno terreno, Posicion posicion) {
        this.terreno = terreno;
        this.posicion = posicion;
        this.estado = new CasillaVacia();
    }

    // TODO: sacar los getters
    @Override
    public Terreno getTerreno() {
        return this.terreno;
    }

    @Override
    public Posicion getPosicion() {
        return posicion;
    }

    @Override
    public Optional<Unidad> getUnidad() {
        return this.estado.obtenerUnidad();
    }

    @Override
    public void ocupar(Unidad unidad) {
        estado.ocupar(unidad, this);
    }

    @Override
    public void recibirEmpuje(Unidad empujada) {
        estado.recibirEmpuje(empujada, this);
    }

    @Override
    public void empujarHacia(Casilla destino) {
        estado.empujarHacia(destino);
    }

    @Override
    public void recibirImpacto(int danio) {
        estado.recibirImpacto(danio, this);
    }

    @Override
    public void desocupar() {
        estado = new CasillaVacia();
    }

    @Override
    public void alojar(Unidad unidad) {
        estado = new CasillaOcupada(unidad);
        unidad.ubicarseEn(this);
    }

    @Override
    public Posicion avanzarDisparoEnLinea(Posicion actual, Direccion direccion, Tablero tablero, Disparo disparo) {
        return estado.avanzarDisparoEnLinea(this, actual, direccion, tablero, disparo);
    }

    @Override
    public boolean estaOcupada() {
        return this.estado.obtenerUnidad().isPresent();
    }

    @Override
    public boolean bloqueaElPaso() {
        return this.terreno.bloqueaMovimiento();
    }

    @Override
    public boolean esHostilParaTerrestre() {
        return this.terreno.esHostilParaTerrestre();
    }

    public void consultarTerreno(Unidad unidad) {
        terreno.recibir(unidad, this);
    }

    public void empujarSobreTerreno(Unidad unidad) {
        terreno.recibirEmpuje(unidad, this);
    }

    public void impactarTerreno(int danio) {
        terreno = terreno.recibirImpacto(danio);
    }
}
