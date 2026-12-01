package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class EscupirAcido implements AtaqueVek {
    private Disparo disparo;

    public EscupirAcido(Disparo disparo) {
        this.disparo = disparo;
    }

    @Override
    public void atacar(Tablero tablero, Casilla origen, Casilla objetivo) {
        if (origen.equals(objetivo) || !tablero.estanAlineadas(origen, objetivo)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }

        Direccion direccion = tablero.direccionEntre(origen, objetivo);
        Casilla primera = tablero.vecinaEn(origen, direccion);
        primera.avanzarDisparoEnLinea(direccion, tablero, disparo);
    }

    @Override
    public boolean puedeAtacarA(Casilla origen, Casilla objetivo, Tablero tablero) {
        if (origen.equals(objetivo) || !tablero.estanAlineadas(origen, objetivo)) {
            return false;
        }

        Direccion direccion = tablero.direccionEntre(origen, objetivo);
        Casilla encontrado = tablero.vecinaEn(origen, direccion).primerObjetivoEnLinea(direccion, tablero);
        return objetivo.equals(encontrado);
    }

    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarLuciernaga(vek);
    }
}
