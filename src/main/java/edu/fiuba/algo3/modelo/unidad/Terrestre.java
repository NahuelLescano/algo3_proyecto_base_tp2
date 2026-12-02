package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Terrestre implements Desplazamiento {
        public void afectar(Efecto efecto, Unidad unidad){
            efecto.afectarTerrestre(unidad);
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
                        vecina.agregarSiEsTransitableTerrestreA(siguienteFrontera);
                    }
                }
                for (Casilla casilla : siguienteFrontera) {
                    if (!alcanzables.contains(casilla)) {
                        alcanzables.add(casilla);
                    }
                }
                frontera = siguienteFrontera;
            }
            return alcanzables;
        }

    @Override
        public List<Posicion> destinosPara(Tablero tablero, Posicion origen, int rango) {
            List<Casilla> libres = new ArrayList<>();
            for (Casilla casilla : casillasAlcanzables(tablero, origen, rango)) {
                casilla.agregarSiEsSueloLibreA(libres);
            }
            List<Posicion> destinos = new ArrayList<>();
            destinos.add(origen);
            for (Casilla casilla : libres) {
                Posicion posicion = casilla.getPosicion();
                if (!destinos.contains(posicion)) {
                    destinos.add(posicion);
                }
            }
            Collections.sort(destinos);
            return destinos;
        }

    }
