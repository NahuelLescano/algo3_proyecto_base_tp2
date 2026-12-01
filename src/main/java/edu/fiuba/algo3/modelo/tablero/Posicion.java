package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Posicion implements Comparable<Posicion> {
    private int columna;
    private int fila;

    public Posicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public Posicion desplazar(Direccion direccion) {
        return new Posicion(direccion.calcularDesplazamientoFila(this.fila),
                direccion.calcularDesplazamientoColumna(this.columna));
    }

    public Direccion direccionHacia(Posicion objetivo) {
        return Direccion.segun(objetivo.fila - this.fila, objetivo.columna - this.columna);
    }

    public boolean esAdyacenteA(Posicion otra) {
        int distancia = Math.abs(this.fila - otra.fila)
                + Math.abs(this.columna - otra.columna);

        return distancia == 1;
    }

    public int distanciaA(Posicion otra) {
        int dFila = Math.abs(otra.fila - this.fila);
        int dColumna = Math.abs(otra.columna - this.columna);

        return dFila + dColumna;
    }

    public boolean estaAlineadaCon(Posicion otra) {
        return this.fila == otra.fila || this.columna == otra.columna;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto)
            return true;
        if (!(objeto instanceof Posicion))
            return false;
        Posicion otra = (Posicion) objeto;
        return fila == otra.fila && columna == otra.columna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.fila, this.columna);
    }

    @Override
    public int compareTo(Posicion otraPosicion) {
        int porFila = Integer.compare(this.fila, otraPosicion.fila);
        if (porFila != 0) return porFila;
        return Integer.compare(this.columna, otraPosicion.columna);
    }

    public List<Posicion> anillo(int radio) {
        List<Posicion> anillo = new ArrayList<>();
        for (int f = fila - radio; f <= fila + radio; f++) {
            for (int c = columna - radio; c <= columna + radio; c++) {
                Posicion candidata = new Posicion(f, c);
                if (distanciaA(candidata) == radio) {
                    anillo.add(candidata);
                }
            }
        }
        return anillo;
    }
}
