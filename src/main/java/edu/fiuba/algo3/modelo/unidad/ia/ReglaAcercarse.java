package edu.fiuba.algo3.modelo.unidad.ia;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.unidad.*;


public class ReglaAcercarse implements ReglaDeComportamiento {
    @Override
    public void resolver(Vek vek, Juego juego) {
        Tablero tablero = juego.getTablero();
        Posicion edificio = tablero.edificioMasCercanoA(vek.posicion());
        Posicion mejor = vek.posicion();

        for (Posicion destino : vek.posiblesDestinos(tablero)) {
            if (destino.distanciaA(edificio) < mejor.distanciaA(edificio)) {
                mejor = destino;
            }
        }
        vek.desplazarseA(tablero, mejor);
    }
}
