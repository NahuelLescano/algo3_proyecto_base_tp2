package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class Mordida implements AtaqueVek {

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (!this.puedeAtacarA(origen, objetivo, tablero)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }
        tablero.daniarEn(objetivo, 2);
    }

    @Override
    public boolean puedeAtacarA(Posicion origen, Posicion objetivo, Tablero tablero) {
        return tablero.buscarCasilla(objetivo) != CasillaInexistente.INSTANCIA
                && origen.esAdyacenteA(objetivo);
    }
}
