package edu.fiuba.algo3.modelo.unidad.ia;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.*;
import edu.fiuba.algo3.modelo.partida.*;
import edu.fiuba.algo3.modelo.unidad.*;

public class ReglaAtacar implements ReglaDeComportamiento {
    private final Objetivo objetivo;
    private final ReglaDeComportamiento siguiente;

    public ReglaAtacar(Objetivo objetivo, ReglaDeComportamiento siguiente) {
        this.objetivo = objetivo;
        this.siguiente = siguiente;
    }

    @Override
    public void resolver(Vek vek, Juego juego) {
        Tablero tablero = juego.getTablero();
        List<Posicion> objetivos = objetivo.posicionesEn(tablero);

        for (Posicion destino : vek.posiblesDestinos(tablero)) {
            for (Direccion direccion : Direccion.values()) {
                if (objetivos.contains(vek.blancoDesde(tablero, destino, direccion))) {
                    vek.desplazarseA(tablero, destino);
                    juego.agregarAtaqueAnunciado(new AtaqueAnunciado(vek, direccion));
                    return;
                }
            }
        }
        siguiente.resolver(vek, juego);
    }
}
