package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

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

    public Terreno getTerreno() {
        return this.terreno;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void ocupar(Unidad unidad) {
        estado.ocupar(unidad, this);
    }

    public void recibirEmpuje(Unidad empujada) {
        estado.recibirEmpuje(empujada, this);
    }

    public void empujarHacia(Casilla destino) {
        estado.empujarHacia(destino);
    }

    public void recibirImpacto(int danio) {
        estado.recibirImpacto(danio, this);
    }

    public void desocupar() {
        estado = new CasillaVacia();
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
    public void alSerClickeada(ManejadorClickCasilla manejador) {
        estado.alSerClickeada(this, manejador);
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
    public Posicion siguienteEnTrayectoria(Posicion actual, Direccion direccion) {
        return estado.siguienteEnTrayectoria(this, actual, direccion);
    }
    @Override
    public void agregarSiEsTransitableTerrestreA(List<Casilla> casillas) {
        estado.agregarSiEsTransitableTerrestreA(this, casillas);
    }

    @Override
    public void agregarSiExisteA(List<Casilla> casillas) {
        if (!casillas.contains(this)) {
            casillas.add(this);
        }
    }

    @Override
    public void agregarSiEsMechA(List<Posicion>  posiciones){
        estado.agregarSiEsMechA(posiciones);
    }
}
