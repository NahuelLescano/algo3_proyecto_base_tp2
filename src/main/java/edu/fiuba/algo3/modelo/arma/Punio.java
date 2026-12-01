package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

import java.util.ArrayList;
import java.util.List;

public class Punio implements Arma {

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!origen.esAdyacenteA(objetivo)) throw new AtaqueInvalidoException("Ataque invalido");
        Direccion dir = origen.direccionHacia(objetivo);
        tablero.daniarEn(objetivo, 2);
        tablero.empujar(objetivo, dir);
    }
    @Override
    public void dibujarMech(RenderizadorCasilla renderizador, Mech mech) {
        renderizador.dibujarMechCombate(mech);
    }

    @Override
    public List<Casilla> objetivosValidos(Tablero tablero, Posicion origen) {
        List<Casilla> objetivos = new ArrayList<>();
        for (Direccion dir : Direccion.values()) {
            Casilla casilla = tablero.buscarCasilla(origen.desplazar(dir));
            casilla.agregarSiExisteA(objetivos);
        }
        return objetivos;
    }

}
