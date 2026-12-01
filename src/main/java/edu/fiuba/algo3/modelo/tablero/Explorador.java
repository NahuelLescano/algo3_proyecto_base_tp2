package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public class Explorador {
    private Map<Casilla, Integer> distancia;
    private Deque<Casilla> pendientes;
    private List<Posicion> alcanzables;
    private Tablero tablero;
    private Unidad unidad;
    private int rango;
    private Casilla origen;

    public Explorador(Tablero tablero, Unidad unidad, int rango) {
        this.tablero = tablero;
        this.unidad = unidad;
        this.rango = rango;

        this.distancia = new HashMap<>();
        this.pendientes = new ArrayDeque<>();
        this.alcanzables = new ArrayList<>();
        this.origen = tablero.buscarCasilla(unidad.posicionEn(tablero));
    }

    public void desde(Casilla casilla) {
        this.origen = casilla;
    }

    public List<Posicion> alcanzables() {
        if (this.rango <= 0 || this.origen == null) {
            return this.alcanzables;
        }

        this.distancia.put(origen, 0);
        this.pendientes.add(origen);

        while (!pendientes.isEmpty()) {
            this.expandir(pendientes.poll());
        }

        this.alcanzables.sort(null);
        return this.alcanzables;
    }

    public void registrarComoAlcanzable(Posicion posicion) {
        this.alcanzables.add(posicion);
    }

    private void expandir(Casilla actual) {
        int pasos = this.distancia.get(actual);
        if (pasos >= this.rango) {
            return;
        }

        for (Casilla vecina : this.tablero.vecinasDe(actual)) {
            this.visitar(vecina, pasos + 1);
        }
    }

    private void visitar(Casilla vecina, int pasos) {
        if (this.distancia.containsKey(vecina)) {
            return;
        }
        if (!this.unidad.puedeAtravesar(vecina)) {
            return;
        }

        this.distancia.put(vecina, pasos);
        this.pendientes.add(vecina);
        if (this.unidad.puedeTerminarEn(vecina)) {
            this.tablero.agregarPosicionDe(vecina, this.alcanzables);
        }
    }
}
