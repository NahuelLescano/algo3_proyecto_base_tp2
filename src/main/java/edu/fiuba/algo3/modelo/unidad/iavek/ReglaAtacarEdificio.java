package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.Optional;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class ReglaAtacarEdificio implements ReglaDeComportamiento {

    @Override
    public Optional<DecisionVek> ejecutar(Vek vek, Tablero tablero) {
        for (Posicion destino : IAVek.candidatas(vek, tablero)) {
            Casilla casillaDestino = tablero.buscarCasilla(destino);

            for (Direccion direccion : Direccion.values()) {
                Casilla objetivo = tablero.vecinaEn(casillaDestino, direccion)
                        .primerObjetivoEnLinea(direccion, tablero);
                if (objetivo.esEdificio() && vek.puedeAtacarA(casillaDestino, objetivo, tablero)) {
                    return Optional.of(new DecisionConAtaque(destino, direccion));
                }
            }
        }

        return Optional.empty();
    }
}
