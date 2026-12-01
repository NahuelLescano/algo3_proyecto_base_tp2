package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;

public class Mapa {
    private Map<Posicion, Casilla> casillasPorPosicion;
    private Map<Casilla, Posicion> posicionesPorCasilla;

    public Mapa() {
        this.casillasPorPosicion = new HashMap<>();
        this.posicionesPorCasilla = new HashMap<>();
    }

    public void agregar(Posicion posicion, Casilla casilla) {
        this.casillasPorPosicion.put(posicion, casilla);
        this.posicionesPorCasilla.put(casilla, posicion);
    }

    public Casilla buscarCasilla(Posicion posicion) {
        return this.casillasPorPosicion.getOrDefault(posicion, CasillaInexistente.INSTANCIA);
    }

    public Casilla vecinaEn(Casilla origen, Direccion direccion) {
        Posicion pos = this.posicionesPorCasilla.get(origen);
        if (pos == null) {
            return CasillaInexistente.INSTANCIA;
        }
        return this.buscarCasilla(pos.desplazar(direccion));
    }

    public List<Casilla> vecinasDe(Casilla origen) {
        Posicion pos = this.posicionesPorCasilla.get(origen);
        if (pos == null) {
            return Collections.emptyList();
        }

        List<Casilla> vecinas = new ArrayList<>();
        for (Direccion direccion : Direccion.values()) {
            Casilla vecina = buscarCasilla(pos.desplazar(direccion));
            if (vecina != CasillaInexistente.INSTANCIA) {
                vecinas.add(vecina);
            }
        }
        return vecinas;
    }

    public boolean sonAdyacentes(Casilla a, Casilla b) {
        Posicion posA = posicionesPorCasilla.get(a);
        Posicion posB = posicionesPorCasilla.get(b);
        return posA != null && posB != null && posA.esAdyacenteA(posB);
    }

    public boolean estanAlineadas(Casilla a, Casilla b) {
        Posicion posA = posicionesPorCasilla.get(a);
        Posicion posB = posicionesPorCasilla.get(b);
        return posA != null && posB != null && posA.estaAlineadaCon(posB);
    }

    public boolean estaADistanciaMinima(Casilla a, Casilla b, int distanciaMinima) {
        Posicion posA = posicionesPorCasilla.get(a);
        Posicion posB = posicionesPorCasilla.get(b);
        return posA != null && posB != null && posA.distanciaA(posB) >= distanciaMinima;
    }

    public Direccion direccionEntre(Casilla origen, Casilla destino) {
        Posicion posOrigen = posicionesPorCasilla.get(origen);
        Posicion posDestino = posicionesPorCasilla.get(destino);
        if (posOrigen == null || posDestino == null) {
            throw new AccionInvalidaException("No se puede calcular direccion fuera del tablero");
        }
        return posOrigen.direccionHacia(posDestino);
    }

    public void agregarPosicionDe(Casilla casilla, Collection<Posicion> destino) {
        Posicion pos = posicionesPorCasilla.get(casilla);
        if (pos != null) {
            destino.add(pos);
        }
    }

    public Collection<Casilla> casillas() {
        return Collections.unmodifiableCollection(this.casillasPorPosicion.values());
    }

    public Posicion posicionDe(Casilla casilla) {
        Posicion pos = this.posicionesPorCasilla.get(casilla);
        if (pos == null) {
            throw new AccionInvalidaException("La casilla no pertenece al tablero");
        }
        return pos;
    }
}
