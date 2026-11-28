package edu.fiuba.algo3.modelo.arma.vek;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;

public class EscupirAcido implements AtaqueVek {
    private Disparo disparo;

    public EscupirAcido(Disparo disparo) {
        this.disparo = disparo;
    }

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (origen.equals(objetivo) || !origen.estaAlineadaCon(objetivo)) {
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
    public boolean puedeAtacarA(Posicion origen, Posicion objetivo, Tablero tablero) {
        if (origen.equals(objetivo) || !origen.estaAlineadaCon(objetivo)) {
            return false;
        }
        Direccion direccion = origen.direccionHacia(objetivo);
        return objetivo.equals(primerObjetivo(tablero, origen, direccion));
    }

    private Posicion primerObjetivo(Tablero tablero, Posicion origen, Direccion direccion) {
        Posicion actual = origen.desplazar(direccion);

        // TODO: raro este ciclo, sigue usando getTerreno. Sigue rompiendo tell dont ask
        while (true) {
            Casilla casilla = tablero.buscarCasilla(actual);
            if (casilla == CasillaInexistente.INSTANCIA) {
                return null;
            }
            if (casilla.estaOcupada() || casilla.getTerreno().bloqueaMovimiento()) {
                return actual;
            }
            actual = actual.desplazar(direccion);
        }
    }
}
