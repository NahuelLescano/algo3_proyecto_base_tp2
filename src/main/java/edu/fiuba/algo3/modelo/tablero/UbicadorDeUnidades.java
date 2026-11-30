package edu.fiuba.algo3.modelo.tablero;


import edu.fiuba.algo3.modelo.excepciones.CasillaOcupadaException;
import edu.fiuba.algo3.modelo.unidad.Unidad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class UbicadorDeUnidades {
    private final Random random;

    public UbicadorDeUnidades(Random random) {
        this.random = random;
    }

    public void ubicar(Tablero tablero, List<? extends Unidad> unidades) {
        List<Posicion> candidatas = generarPosicionesMezcladas(8, 8);
        int indice = 0;

        for (Unidad unidad : unidades) {
            indice = ubicarUnidad(tablero, unidad, candidatas, indice);
        }
    }

    private int ubicarUnidad(Tablero tablero, Unidad unidad, List<Posicion> candidatas, int inicio) {
        for (int i = inicio; i < candidatas.size(); i++) {
            try {
                tablero.colocarUnidad(unidad, candidatas.get(i));
                return i + 1;
            } catch (CasillaOcupadaException ignored) {
                // Casilla no disponible; intenta en la siguiente
            }
        }
        throw new IllegalStateException("No hay suficientes casillas disponibles para ubicar las unidades.");
    }

    private List<Posicion> generarPosicionesMezcladas(int filas, int columnas) {
        List<Posicion> posiciones = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                posiciones.add(new Posicion(f, c));
            }
        }
        Collections.shuffle(posiciones, random);
        return posiciones;
    }
}