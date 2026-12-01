package edu.fiuba.algo3.modelo.tablero;

import edu.fiuba.algo3.modelo.excepciones.ValorInvalidoException;

public enum Direccion {
    NORTE(-1, 0),  // se disminuye la fila
    SUR(1, 0), // aumenta la fila
    ESTE(0, 1),  // aumenta la columna
    OESTE(0, -1);  // disminuye la columna

    private final int desplazamientoEnFila;
    private final int desplazamientoEnColumna;

    private Direccion(int desplazamientoEnFila, int desplazamientoEnColumna) {
        this.desplazamientoEnFila = desplazamientoEnFila;
        this.desplazamientoEnColumna = desplazamientoEnColumna;
    }

    public boolean coincideCon(int fila, int columna) {
        return Integer.signum(fila) == Integer.signum(this.desplazamientoEnFila)
               && Integer.signum(columna) == Integer.signum(this.desplazamientoEnColumna);
    }

    public static Direccion segun(int fila, int columna) {
        int f = Integer.signum(fila);
        int c = Integer.signum(columna);
        for (Direccion direccion : values()) {
            if (direccion.desplazamientoEnFila == f && direccion.desplazamientoEnColumna == c) {
                return direccion;
            }
        }
        throw new ValorInvalidoException("No hay dirección cardinal para ese desplazamiento");
    }

    public int calcularDesplazamientoFila(int fila) {
        return fila + this.desplazamientoEnFila;
    }

    public int calcularDesplazamientoColumna(int columna) {
        return columna + this.desplazamientoEnColumna;
    }

}
