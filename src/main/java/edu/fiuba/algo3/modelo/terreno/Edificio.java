package edu.fiuba.algo3.modelo.terreno;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.estructura.Daniable;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Edificio extends Obstaculo implements Daniable {
    private static final char SIMBOLO = 'E';

    private int vida;
    private List<ObservadorEdificio> observadores;

    public Edificio(int vida) {
        this.vida = vida;
        this.observadores = new ArrayList<>();
    }

    @Override
    public Terreno recibirImpacto(int danio) {
        this.recibirDanio(danio);
        if (this.vida <= 0) {
            return new Suelo();
        }
        return this;
    }

    @Override
    public char obtenerSimbolo() {
        return SIMBOLO;
    }

    @Override
    public void avanzarDisparoEnLinea(Casilla actual, Direccion direccion, Tablero tablero, Disparo disparo) {
        disparo.impactarEn(actual);
    }

    @Override
    public void recibirDanio(int danio) {
        this.vida -= danio;
        if (this.vida <= 0) {
            this.observadores.forEach(ObservadorEdificio::enEdificioDestruido);
        }
    }

    @Override
    public boolean esEdificio() {
        return true;
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        renderizador.dibujarEdificio(this.vida);
    }

    @Override
    public void registrarObservador(ObservadorEdificio observador) {
        this.observadores.add(observador);
    }
}
