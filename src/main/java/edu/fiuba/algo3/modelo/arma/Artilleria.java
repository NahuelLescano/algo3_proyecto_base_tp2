package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

import java.util.ArrayList;
import java.util.List;

public class Artilleria implements Arma {

    private int danio = 1;
    private int distanciaMinima = 2;

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!esObjetivoValido(origen, objetivo)) {
            throw new AtaqueInvalidoException("Objetivo invalido para artilleria");
        }

        tablero.daniarEn(objetivo, danio);

        for (Direccion direccion : Direccion.values()) {
            Posicion vecina = objetivo.desplazar(direccion);
            tablero.empujar(vecina, direccion);
        }
    }

    private boolean esObjetivoValido(Posicion origen, Posicion objetivo) {
        return origen.estaAlineadaCon(objetivo)
                && origen.distanciaA(objetivo) >= distanciaMinima;
    }
    @Override
    public void dibujarMech(RenderizadorCasilla renderizador, Mech mech) {
        renderizador.dibujarMechArtillero(mech);
    }

    @Override
    public List<Casilla> objetivosValidos(Tablero tablero, Posicion origen) {
        List<Casilla> objetivos = new ArrayList<>();
        for (Direccion dir : Direccion.values()) {
            Posicion actual = origen.desplazar(dir).desplazar(dir);
            Casilla casilla = tablero.buscarCasilla(actual);
            while (casilla != CasillaInexistente.INSTANCIA) {
                objetivos.add(casilla);
                actual = actual.desplazar(dir);
                casilla = tablero.buscarCasilla(actual);
            }
        }
        return objetivos;
    }

}
