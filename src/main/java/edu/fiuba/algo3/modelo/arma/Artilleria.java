package edu.fiuba.algo3.modelo.arma;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Artilleria implements Arma {
    private int danio;
    private int distanciaMinima;

    public Artilleria() {
        this.danio = 1;
        this.distanciaMinima = 2;
    }

    @Override
    public void atacar(Tablero tablero, Casilla origen, Casilla objetivo) {
        if (!this.esObjetivoValido(tablero, origen, objetivo)) {
            throw new AtaqueInvalidoException("Objetivo invalido para artilleria");
        }

        objetivo.recibirImpacto(danio);

        for (Direccion direccion : Direccion.values()) {
            Casilla vecina = tablero.vecinaEn(objetivo, direccion);
            Casilla destinoEmpuje = tablero.vecinaEn(vecina, direccion);
            vecina.empujarHacia(destinoEmpuje);
        }
    }

    private boolean esObjetivoValido(Tablero tablero, Casilla origen, Casilla objetivo) {
        return tablero.estanAlineadas(origen, objetivo) && tablero.estaADistanciaMinima(origen, objetivo, distanciaMinima);
    }
    @Override
    public void dibujarMech(RenderizadorCasilla renderizador, Mech mech) {
        renderizador.dibujarMechArtillero(mech);
    }
}
