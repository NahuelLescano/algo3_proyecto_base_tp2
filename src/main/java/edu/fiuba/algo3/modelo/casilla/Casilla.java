package edu.fiuba.algo3.modelo.casilla;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public interface Casilla extends Destino {
    void ocupar(Unidad unidad);
    void desocupar();
    void recibirEmpuje(Unidad empujada);
    void empujarHacia(Casilla destino);
    void recibirImpacto(int danio);
    void avanzarDisparoEnLinea(Direccion direccion, Tablero tablero, Disparo disparo);
    void registrarObservador(ObservadorEdificio observador);
    boolean estaOcupada();
    boolean bloqueaElPaso();
    boolean esHostilParaTerrestre();
    Casilla primerObjetivoEnLinea(Direccion direccion, Tablero tablero);
    boolean esEdificio();
    boolean tieneMechVivo();
}
