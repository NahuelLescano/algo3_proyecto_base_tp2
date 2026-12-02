package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.efecto.*;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

import java.util.ArrayList;
import java.util.List;

public class Canion implements Arma {

    private Disparo disparo; 

    public Canion(Disparo disparo){
        this.disparo = disparo;
    }

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (origen.equals(objetivo)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }

        Direccion direccion = origen.direccionHacia(objetivo);
        Posicion actual = origen.desplazar(direccion);

        while (actual != null) {
            actual = tablero.buscarCasilla(actual)
                            .avanzarDisparoEnLinea(actual, direccion, tablero, disparo);
        }
    }
    @Override
    public void dibujarMech(RenderizadorCasilla renderizador, Mech mech) {
        renderizador.dibujarMechCanon(mech);
    }

    @Override
    public List<Casilla> objetivosValidos(Tablero tablero, Posicion origen) {
        List<Casilla> objetivos = new ArrayList<>();
        for (Direccion dir : Direccion.values()) {
            Posicion actual = origen.desplazar(dir);
            while (actual != null && tablero.buscarCasilla(actual) != CasillaInexistente.INSTANCIA) {
                Casilla casilla = tablero.buscarCasilla(actual);
                objetivos.add(casilla);
                actual = casilla.siguienteEnTrayectoria(actual, dir);
            }
        }
        return objetivos;
    }



}
