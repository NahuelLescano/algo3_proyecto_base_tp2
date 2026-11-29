package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GeneradorDeMapa {

    private static final int TAMANIO = 8;
    private static final int CANTIDAD_EDIFICIOS = 5;
    private static final int MAX_MONTANIAS = 6;
    private static final int MAX_AGUA = 6;
    private static final int MAX_ACIDO = 4;
    private static final char SUELO = '-';

    private final Random random;

    public GeneradorDeMapa(Random random) {
        this.random = random;
    }

    public String[] generar() {
        Map<Posicion, Character> simbolos = new HashMap<>();
        Iterator<Posicion> posiciones = posicionesMezcladas().iterator();

        colocar(simbolos, posiciones, 'E', CANTIDAD_EDIFICIOS);
        colocar(simbolos, posiciones, 'M', random.nextInt(MAX_MONTANIAS + 1));
        colocar(simbolos, posiciones, 'A', random.nextInt(MAX_AGUA + 1));
        colocar(simbolos, posiciones, 'X', random.nextInt(MAX_ACIDO + 1));

        return aFilas(simbolos);
    }

    private List<Posicion> posicionesMezcladas() {
        List<Posicion> posiciones = new ArrayList<>();
        for (int fila = 0; fila < TAMANIO; fila++) {
            for (int columna = 0; columna < TAMANIO; columna++) {
                posiciones.add(new Posicion(fila, columna));
            }
        }
        Collections.shuffle(posiciones, random);
        return posiciones;
    }

    private void colocar(Map<Posicion, Character> simbolos, Iterator<Posicion> posiciones,
                         char simbolo, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            simbolos.put(posiciones.next(), simbolo);
        }
    }

    private String[] aFilas(Map<Posicion, Character> simbolos) {
        String[] filas = new String[TAMANIO];
        for (int fila = 0; fila < TAMANIO; fila++) {
            StringBuilder linea = new StringBuilder();
            for (int columna = 0; columna < TAMANIO; columna++) {
                char simbolo = simbolos.getOrDefault(new Posicion(fila, columna), SUELO);
                linea.append(simbolo);
            }
            filas[fila] = linea.toString();
        }
        return filas;
    }
}