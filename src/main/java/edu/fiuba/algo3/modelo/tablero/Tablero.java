package edu.fiuba.algo3.modelo.tablero;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaDelTablero;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class Tablero {
    private Mapa mapa;
    private int radioMaximo;

    public Tablero(String[] mapaTexto, ParserTablero parser) {
        if (mapaTexto == null || mapaTexto.length == 0) {
            throw new IllegalArgumentException("El mapa no puede ser nulo o vacío");
        }

        this.mapa = new Mapa();
        int columnas = 0;
        for (int fila = 0; fila < mapaTexto.length; fila++) {
            String linea = mapaTexto[fila];
            columnas = Math.max(columnas, linea.length());
            for (int columna = 0; columna < linea.length(); columna++) {
                Posicion posicion = new Posicion(fila, columna);
                Terreno terreno = parser.convertirCaracterATerreno(linea.charAt(columna));
                this.mapa.agregar(posicion, new CasillaDelTablero(terreno));
            }
        }
        this.radioMaximo = columnas + mapaTexto.length;
    }

    public Casilla buscarCasilla(Posicion posicion) {
        return this.mapa.buscarCasilla(posicion);
    }

    public Casilla vecinaEn(Casilla origen, Direccion direccion) {
        return this.mapa.vecinaEn(origen, direccion);
    }

    public List<Casilla> vecinasDe(Casilla origen) {
        return this.mapa.vecinasDe(origen);
    }

    public boolean sonAdyacentes(Casilla a, Casilla b) {
        return this.mapa.sonAdyacentes(a, b);
    }

    public boolean estaADistanciaMinima(Casilla a, Casilla b, int distanciaMinima) {
        return this.mapa.estaADistanciaMinima(a, b, distanciaMinima);
    }

    public Direccion direccionEntre(Casilla origen, Casilla destino) {
        return this.mapa.direccionEntre(origen, destino);
    }

    public void agregarPosicionDe(Casilla casilla, Collection<Posicion> destino) {
        this.mapa.agregarPosicionDe(casilla, destino);
    }

    public void colocarUnidad(Unidad unidad, Posicion posicion) {
        this.buscarCasilla(posicion).ocupar(unidad);
    }

    public void moverUnidad(Unidad unidad, Posicion posicion) {
        this.buscarCasilla(posicion).ocupar(unidad);
    }

    public void daniarEn(Posicion posicion, int danio) {
        this.buscarCasilla(posicion).recibirImpacto(danio);
    }

    public void empujar(Posicion origen, Direccion direccion) {
        Casilla casillaOrigen = this.buscarCasilla(origen);
        Casilla casillaDestino = this.buscarCasilla(origen.desplazar(direccion));
        casillaOrigen.empujarHacia(casillaDestino);
    }

    public boolean estanAlineadas(Casilla a, Casilla b) {
        return this.mapa.estanAlineadas(a, b);
    }

    public void registrarObservadorEnEdificios(ObservadorEdificio observador) {
        this.mapa.casillas().forEach(casilla -> casilla.registrarObservador(observador));
    }

    public Posicion sueloLibreAlAzar(Random random) {
        List<Casilla> candidatas = new ArrayList<>();
        for (Casilla casilla : this.mapa.casillas()) {
            casilla.agregarSiEsSueloLibreA(candidatas);
        }
        if (candidatas.isEmpty()) {
            throw new AccionInvalidaException("No quedan casillas de suelo libres");
        }
        Casilla elegida = candidatas.get(random.nextInt(candidatas.size()));
        return this.mapa.posicionDe(elegida);
    }

    public void emergerEn(Posicion posicion, Vek vek, List<Vek> enJuego) {
        this.buscarCasilla(posicion).recibirEmergencia(vek, enJuego);
    }

    public Posicion edificioMasCercanoA(Posicion origen) {
        for (int radio = 1; radio <= radioMaximo; radio++) {
            for (Posicion candidata : origen.anillo(radio)) {
                if (this.buscarCasilla(candidata).esEdificio()) {
                    return candidata;
                }
            }
        }
        return origen;
    }

    public Collection<Casilla> getCasillas() {
        return this.mapa.casillas();
    }

    public List<Posicion> casillasAlcanzables(Unidad unidad, int rango) {
        Explorador exp = new Explorador(this, unidad, rango);
        return exp.alcanzables();
    }

    public Posicion posicionDe(Casilla casilla) {
        return this.mapa.posicionDe(casilla);
    }
}
