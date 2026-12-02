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

public interface Casilla extends Destino {
    Terreno getTerreno();
    Posicion getPosicion();
    void ocupar(Unidad unidad);
    void recibirEmpuje(Unidad empujada);
    void empujarHacia(Casilla destino);
    void recibirImpacto(int danio);
    void desocupar();
    Posicion avanzarDisparoEnLinea(Posicion actual, Direccion direccion, Tablero tablero, Disparo disparo);
    void agregarSiEsSueloLibreA(List<Casilla> casillas);
    void dibujarEn(RenderizadorCasilla renderizador);
    void recibirEmergencia(Vek vek, List<Vek> enJuego);
    void agregarSiEsEdificioA(List<Posicion> posiciones);
    void alSerClickeada(ManejadorClickCasilla manejador);
    Posicion siguienteEnTrayectoria(Posicion actual, Direccion direccion);
    void agregarSiEsTransitableTerrestreA(List<Casilla> casillas);
    void agregarSiExisteA(List<Casilla> casillas);
    void agregarSiEsMechA(List<Posicion>  posiciones);
}
