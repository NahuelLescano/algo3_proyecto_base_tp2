package edu.fiuba.algo3.modelo.casilla;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface Casilla extends Destino {
    void ocupar(Unidad unidad);
    void desocupar();
    void recibirEmpuje(Unidad empujada);
    void empujarHacia(Casilla destino);
    void recibirImpacto(int danio);

    void avanzarDisparoEnLinea(Direccion direccion, Tablero tablero, Disparo disparo);
    Casilla primerObjetivoEnLinea(Direccion direccion, Tablero tablero);
    void registrarObservador(ObservadorEdificio observador);
    boolean estaOcupada();
    boolean bloqueaElPaso();
    boolean esHostilParaTerrestre();
    boolean esEdificio();
    boolean tieneMechVivo();

    void agregarSiTerrenoEsSueloLibreA(List<Casilla> casillas);
    void agregarSiEsEdificioA(List<Posicion> posiciones);
    void agregarSiEsSueloLibreA(List<Casilla> casillas);
    void dibujarEn(RenderizadorCasilla renderizador);
    void recibirEmergencia(Vek vek, List<Vek> enJuego);
}
