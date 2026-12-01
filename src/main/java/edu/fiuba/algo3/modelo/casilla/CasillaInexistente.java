package edu.fiuba.algo3.modelo.casilla;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class CasillaInexistente implements Casilla {
    public static final CasillaInexistente INSTANCIA = new CasillaInexistente();

    @Override
    public void alojar(Unidad unidad) {
        throw new AccionInvalidaException("Casilla fuera del tablero");
    }

    @Override
    public void ocupar(Unidad unidad) {
        throw new AccionInvalidaException("Casilla fuera del tablero");
    }

    @Override
    public void desocupar() {
    }

    @Override
    public void recibirEmpuje(Unidad empujada) {
    }

    @Override
    public void empujarHacia(Casilla destino) {
    }

    @Override
    public void recibirImpacto(int danio) {
        throw new AccionInvalidaException("Casilla fuera del tablero");
    }

    @Override
    public void avanzarDisparoEnLinea(Direccion direccion, Tablero tablero, Disparo disparo) {
    }

    @Override
    public void registrarObservador(ObservadorEdificio observador) {
    }

    @Override
    public boolean estaOcupada() {
        return false;
    }

    @Override
    public boolean bloqueaElPaso() {
        return true;
    }

    @Override
    public boolean esHostilParaTerrestre() {
        return false;
    }

    @Override
    public Casilla primerObjetivoEnLinea(Direccion direccion, Tablero tablero) {
        return this;
    }

    @Override
    public boolean esEdificio() {
        return false;
    }

    @Override
    public boolean tieneMechVivo() {
        return false;
    }

    @Override
    public void agregarSiEsSueloLibreA(List<Casilla> casillas) {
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

}
