package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaDelTablero;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.terreno.Edificio;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public class Tablero {

    // TODO: leve, pero podriamos crear una clase mapa, en vez de tener la variable aca
    private final Map<Posicion, Casilla> casillas;

    public Tablero(String[] mapa, ParserTablero parser) {
        if (mapa == null || mapa.length == 0) {
            throw new IllegalArgumentException("El mapa no puede ser nulo o vacío");
        }
        this.casillas = new HashMap<>();
        for (int fila = 0; fila < mapa.length; fila++) {
            String linea = mapa[fila];
            for (int columna = 0; columna < linea.length(); columna++) {
                Posicion posicion = new Posicion(fila, columna);
                Terreno terreno = parser.convertirCaracterATerreno(linea.charAt(columna));
                casillas.put(posicion, new CasillaDelTablero(terreno, posicion));
            }
        }
    }

    public Casilla buscarCasilla(Posicion posicion) {
        return casillas.getOrDefault(posicion, CasillaInexistente.INSTANCIA);
    }

    private Casilla buscarCasillaExistente(Posicion posicion) {
        Casilla casilla = buscarCasilla(posicion);
        if (casilla == CasillaInexistente.INSTANCIA) {
            throw new AccionInvalidaException("Casilla fuera del tablero");
        }
        return casilla;
    }

    public void colocarUnidad(Unidad unidad, Posicion posicion) {
        buscarCasillaExistente(posicion).ocupar(unidad);
    }

    public void daniarEn(Posicion posicion, int danio) {
        buscarCasillaExistente(posicion).recibirImpacto(danio);
    }

    public void moverUnidad(Unidad unidad, Posicion posicion) {
        buscarCasillaExistente(posicion).ocupar(unidad);
    }

    public void empujar(Posicion origen, Direccion direccion) {
        Casilla casillaOrigen = buscarCasilla(origen);
        Casilla casillaDestino = buscarCasilla(origen.desplazar(direccion));

        if (casillaOrigen == CasillaInexistente.INSTANCIA
                || casillaDestino == CasillaInexistente.INSTANCIA) {
            return;
        }

        casillaOrigen.empujarHacia(casillaDestino);
    }

    public void registrarObservadorEnEdificios(ObservadorEdificio observador) {
        for (Casilla casilla : casillas.values()) {
            // TODO: rompe tell dont ask y hace una conversion de tipos despues
            Terreno terreno = casilla.getTerreno();
            if (terreno instanceof Edificio) {
                ((Edificio) terreno).agregarObservador(observador);
            }
        }
    }

    public Collection<Casilla> getCasillas() {
        return Collections.unmodifiableCollection(casillas.values());
    }

    public List<Posicion> casillasAlcanzables(Unidad unidad, int rango) {
        List<Posicion> alcanzables = new ArrayList<>();

        if (unidad == null || rango <= 0) {
            return alcanzables;
        }

        Posicion origen = unidad.posicion();
        if (buscarCasilla(origen) == CasillaInexistente.INSTANCIA) {
            return alcanzables;
        }

        Map<Posicion, Integer> distancia = new HashMap<>();
        Deque<Posicion> pendientes = new ArrayDeque<>();

        distancia.put(origen, 0);
        pendientes.add(origen);

        while (!pendientes.isEmpty()) {
            Posicion actual = pendientes.poll();
            int pasos = distancia.get(actual);

            if (pasos >= rango) {
                continue;
            }

            for (Direccion direccion : Direccion.values()) {
                Posicion vecina = actual.desplazar(direccion);
                Casilla casilla = buscarCasilla(vecina);

                if (casilla == CasillaInexistente.INSTANCIA || distancia.containsKey(vecina)) {
                    continue;
                }
                if (!unidad.puedeAtravesar(casilla)) {
                    continue;
                }

                distancia.put(vecina, pasos + 1);
                pendientes.add(vecina);

                if (unidad.puedeTerminarEn(casilla)) {
                    alcanzables.add(vecina);
                }
            }
        }

        alcanzables.sort(Comparator.comparingInt(Posicion::getFila)
                .thenComparingInt(Posicion::getColumna));

        return alcanzables;
    }
}
