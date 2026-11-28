package edu.fiuba.algo3.modelo.unidad.iavek;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class ReglaAtacarMech implements ReglaDeComportamiento {

    @Override
    public DecisionVek ejecutar(Vek vek, Tablero tablero) {
        for (Posicion destino : IAVek.candidatas(vek, tablero)) {
            for (Direccion direccion : Direccion.values()) {
                Posicion objetivo = destino.desplazar(direccion);
                Casilla casilla = tablero.buscarCasilla(objetivo);

                if (casilla == CasillaInexistente.INSTANCIA) {
                    continue;
                }
                if (!tieneMechVivo(casilla)) {
                    continue;
                }
                if (vek.puedeAtacarA(destino, objetivo, tablero)) {
                    return new DecisionVek(destino, direccion);
                }
            }
        }
        return null;
    }

    private boolean tieneMechVivo(Casilla casilla) {
        return casilla.getUnidad()
                .filter(unidad -> unidad instanceof Mech)
                .filter(Unidad::estaVivo)
                .isPresent();
    }
}
