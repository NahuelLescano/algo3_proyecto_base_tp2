package edu.fiuba.algo3.modelo.unidad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

public class Volador implements Desplazamiento {

    @Override
    public void afectar(Efecto efecto, Unidad unidad) {
        efecto.afectarVolador(unidad);
    }

    @Override
    public List<Casilla> casillasAlcanzables(Tablero tablero, Posicion origen, int rango) {
        List<Casilla> alcanzables = new ArrayList<>();
        List<Casilla> frontera = new ArrayList<>();
        frontera.add(tablero.buscarCasilla(origen));

        for (int paso = 0; paso < rango; paso++) {
            List<Casilla> siguienteFrontera = new ArrayList<>();
            for (Casilla actual : frontera) {
                for (Direccion dir : Direccion.values()) {
                    Casilla vecina = tablero.buscarCasilla(actual.getPosicion().desplazar(dir));
                    vecina.agregarSiExisteA(siguienteFrontera);
                }
            }
            for (Casilla casilla : siguienteFrontera) {
                casilla.agregarSiEsTransitableTerrestreA(alcanzables);
            }
            frontera = siguienteFrontera;
        }
        alcanzables.remove(tablero.buscarCasilla(origen));
        return alcanzables;
    }

    @Override
    public List<Posicion> destinosPara(Tablero tablero, Posicion origen, int rango) {
        List<Posicion> destinos = new ArrayList<>();
        destinos.add(origen);
        for (Casilla casilla : casillasAlcanzables(tablero, origen, rango)) {
            Posicion posicion = casilla.getPosicion();
            if (!destinos.contains(posicion)) {
                destinos.add(posicion);
            }
        }
        Collections.sort(destinos);
        return destinos;
    }
}