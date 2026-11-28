package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class ReglaAcercarseEdificio implements ReglaDeComportamiento {

    @Override
    public DecisionVek ejecutar(Vek vek, Tablero tablero) {
        List<Posicion> edificios = posicionesDeEdificios(tablero);
        if (edificios.isEmpty()) {
            return null;
        }

        Posicion mejorDestino = vek.posicion();
        int mejorDistancia = distanciaAlEdificioMasCercano(mejorDestino, edificios);

        for (Posicion candidata : IAVek.candidatas(vek, tablero)) {
            int distancia = distanciaAlEdificioMasCercano(candidata, edificios);
            if (distancia < mejorDistancia) {
                mejorDistancia = distancia;
                mejorDestino = candidata;
            }
        }

        return DecisionVek.sinAtaque(mejorDestino);
    }

    private List<Posicion> posicionesDeEdificios(Tablero tablero) {
        List<Posicion> edificios = new ArrayList<>();
        for (Casilla casilla : tablero.getCasillas()) {
            if (casilla.getTerreno() instanceof Edificio) {
                edificios.add(casilla.getPosicion());
            }
        }
        return edificios;
    }

    private int distanciaAlEdificioMasCercano(Posicion posicion, List<Posicion> edificios) {
        int distancia = Integer.MAX_VALUE;
        for (Posicion edificio : edificios) {
            distancia = Math.min(distancia, posicion.distanciaA(edificio));
        }
        return distancia;
    }
}
