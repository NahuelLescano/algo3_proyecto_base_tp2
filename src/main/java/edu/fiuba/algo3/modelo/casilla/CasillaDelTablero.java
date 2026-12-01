package edu.fiuba.algo3.modelo.casilla;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class CasillaDelTablero implements Casilla {
    private Terreno terreno;
    private EstadoCasilla estado;

    public CasillaDelTablero(Terreno terreno) {
        this.terreno = terreno;
        this.estado = new CasillaVacia();
    }

    public void consultarTerreno(Unidad unidad) {
        this.terreno.recibir(unidad, this);
    }

    public void empujarSobreTerreno(Unidad unidad) {
        this.terreno = this.terreno.recibirEmpuje(unidad, this);
    }

    public void impactarTerreno(int danio) {
        this.terreno = terreno.recibirImpacto(danio);
    }

    public void avanzarDisparoSobreTerreno(Direccion direccion, Tablero tablero, Disparo disparo) {
        this.terreno.avanzarDisparoEnLinea(this, direccion, tablero, disparo);
    }

    @Override
    public void ocupar(Unidad unidad) {
        this.estado.ocupar(unidad, this);
    }

    @Override
    public void desocupar() {
        this.estado = new CasillaVacia();
    }

    @Override
    public void alojar(Unidad unidad) {
        estado = new CasillaOcupada(unidad);
        unidad.ubicarseEn(this);
    }

    @Override
    public void recibirEmpuje(Unidad empujada) {
        this.estado.recibirEmpuje(empujada, this);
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

    @Override
    public void registrarObservador(ObservadorEdificio observador) {
        this.terreno.registrarObservador(observador);
    }

    @Override
    public void empujarHacia(Casilla destino) {
        this.estado.empujarHacia(destino);
    }

    @Override
    public void recibirImpacto(int danio) {
        this.estado.recibirImpacto(danio, this);
    }

    @Override
    public void avanzarDisparoEnLinea(Direccion direccion, Tablero tablero, Disparo disparo) {
        this.estado.avanzarDisparoEnLinea(this, direccion, tablero, disparo);
    }

    @Override
    public Casilla primerObjetivoEnLinea(Direccion direccion, Tablero tablero) {
        if (this.estaOcupada() || this.bloqueaElPaso()) {
            return this;
        }
        return tablero.vecinaEn(this, direccion).primerObjetivoEnLinea(direccion, tablero);
    }

    @Override
    public boolean esEdificio() {
        return this.terreno.esEdificio();
    }

    @Override
    public boolean tieneMechVivo() {
        return this.estado.tieneMechVivo();
    }

    @Override
    public void agregarSiEsSueloLibreA(List<Casilla> casillas) {
        estado.agregarSiEsSueloLibreA(this, casillas);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        terreno.dibujarEn(renderizador);
        estado.dibujarEn(renderizador);
    }

    public void recibirEmergencia(Vek vek, List<Vek> enJuego) {
        estado.recibirEmergencia(vek, this, enJuego);
    }

    @Override
    public void agregarSiEsEdificioA(List<Posicion> posiciones) {
        terreno.agregarSiEsEdificio(posicion, posiciones);
    }

    @Override
    public void agregarSiTerrenoEsSueloLibreA(List<Casilla> casillas) {
        this.terreno.agregarSiEsSueloLibre(this, casillas);
    }
}
