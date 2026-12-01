package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Canion implements Arma {
    private Disparo disparo;

    public Canion(Disparo disparo) {
        this.disparo = disparo;
    }

    @Override
    public void atacar(Tablero tablero, Casilla origen, Casilla objetivo) {
        if (origen.equals(objetivo) || !tablero.estanAlineadas(origen, objetivo)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }
        Direccion dir = tablero.direccionEntre(origen, objetivo);
        Casilla primera = tablero.vecinaEn(origen, dir);
        primera.avanzarDisparoEnLinea(dir, tablero, disparo);
    }

    @Override
    public void dibujarMech(RenderizadorCasilla renderizador, Mech mech) {
        renderizador.dibujarMechCanon(mech);
    }
}
