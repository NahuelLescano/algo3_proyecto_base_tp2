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

public class CasillaInexistente implements Casilla {
    public static CasillaInexistente INSTANCIA = new CasillaInexistente();

    public Posicion getPosicion() {
        return new Posicion(-1, -1);
    }

    public void ocupar(Unidad unidad) {
        unidad.noPudeMoverme();
    }

    public void recibirEmpuje(Unidad empujada) {

    }

    public void empujarHacia(Casilla destino) {

    }

    public void recibirImpacto(int danio) {

    }

    public void desocupar() {

    }

    public void alojar(Unidad unidad) {

    }

    public Terreno getTerreno() {
        return null;
    }

    @Override
    public Posicion avanzarDisparoEnLinea(Posicion actual, Direccion direccion, Tablero tablero, Disparo disparo) {
        return null;
    }

    @Override
    public void agregarSiEsSueloLibreA(List<Casilla> casillas) {
    }

    @Override
    public void alSerClickeada(ManejadorClickCasilla manejador) {
        // Fuera del tablero: no dispara acciones
    }


    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        // No dibuja nada porque está fuera de los límites del tablero
    }

    public void recibirEmergencia(Vek vek, List<Vek> enJuego) {
    }

    @Override
    public void agregarSiEsEdificioA(List<Posicion> posiciones) {
    }

    @Override
    public Posicion siguienteEnTrayectoria(Posicion actual, Direccion direccion) {
        return null;
    }

    @Override
    public void agregarSiEsTransitableTerrestreA(List<Casilla> casillas) {

    }

    @Override
    public void agregarSiExisteA(List<Casilla> casillas) {

    }

    @Override
    public void agregarSiEsMechA(List<Posicion>  posiciones){
    }
    
}
