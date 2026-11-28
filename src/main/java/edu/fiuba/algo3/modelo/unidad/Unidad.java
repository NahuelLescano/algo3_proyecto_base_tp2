package edu.fiuba.algo3.modelo.unidad;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;
import edu.fiuba.algo3.modelo.unidad.estado.Contaminada;
import edu.fiuba.algo3.modelo.unidad.estado.EstadoUnidad;
import edu.fiuba.algo3.modelo.unidad.estado.Sano;
import edu.fiuba.algo3.modelo.unidad.estado.Sumergido;

public abstract class Unidad {
    private int vidaActual;
    private int movimiento;
    protected Desplazamiento desplazamiento;
    private Casilla casilla;
    private List<EstadoUnidad> estados;
    private EstadoUnidad sano;
    private EstadoUnidad contaminada;

    public Unidad(int vida) {
        this(vida, 0, null);

        this.casilla = CasillaInexistente.INSTANCIA;
        this.estados = new ArrayList<>();
        this.sano = new Sano();
        this.contaminada = new Contaminada();
    }

    public Unidad(int vida, Desplazamiento desplazamiento) {
        this(vida, 0, desplazamiento);

        this.casilla = CasillaInexistente.INSTANCIA;
        this.estados = new ArrayList<>();
        this.sano = new Sano();
        this.contaminada = new Contaminada();
    }

    public Unidad(int vida, int movimiento, Desplazamiento desplazamiento) {
        this.casilla = CasillaInexistente.INSTANCIA;
        this.estados = new ArrayList<>();
        this.sano = new Sano();
        this.contaminada = new Contaminada();

        this.vidaActual = vida;
        this.movimiento = movimiento;
        this.desplazamiento = desplazamiento;
        if (desplazamiento != null) {
            agregarEstado(sano);
        }

    }

    public void asignarDesplazamiento(Desplazamiento desplazamiento) {
        this.desplazamiento = desplazamiento;
    }

    public List<Posicion> casillasAlcanzables(Tablero tablero) {
        return tablero.casillasAlcanzables(this, movimiento);
    }

    public boolean puedeMoverseA(Posicion destino, Tablero tablero) {
        return casillasAlcanzables(tablero).contains(destino);
    }

    public boolean puedeAtravesar(Casilla casilla) {
        return desplazamiento != null && desplazamiento.puedeAtravesar(casilla);
    }

    public boolean puedeTerminarEn(Casilla casilla) {
        return desplazamiento != null && desplazamiento.puedeTerminarEn(casilla);
    }

    public void ubicarseEn(Casilla nueva) {
        estados.removeIf(estado -> estado instanceof Sumergido);
        casilla.desocupar();
        casilla = nueva;
    }

    public Posicion posicion() {
        return casilla.getPosicion();
    }

    protected Casilla obtenerCasillaActual() {
        return this.casilla;
    }

    public void morir() {
        casilla.desocupar();
        casilla = CasillaInexistente.INSTANCIA;
        vidaActual = 0;
    }

    public void recibirDanio(int danio) {
        if (danio < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }

        for (EstadoUnidad estado : estados) {
            danio = estado.modificar(danio);
        }
        vidaActual = Math.max(0, vidaActual - danio);
    }

    // TODO: es necesario?
    public int getVidaActual() {
        return vidaActual;
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public void registrarMovimiento() {
    }

    public void sufrir(Efecto efecto) {
        desplazamiento.afectar(efecto, this);
    }

    public void noPudeMoverme() {
    }

    protected List<EstadoUnidad> obtenerEstadosActuales() {
        return this.estados;
    }

    protected void reemplazarEstados(List<EstadoUnidad> nuevosEstados) {
        this.estados.clear();
        this.estados.addAll(nuevosEstados);
    }

    public void agregarEstado(EstadoUnidad estado) {
        estados.add(estado);
    }

    public abstract void hundirse();

    public void contaminar() {
        if (estados.contains(contaminada)) {
            return;
        }
        quitarEstado(sano);
        agregarEstado(contaminada);
    }

    public void quitarEstado(EstadoUnidad estado) {
        estados.remove(estado);
    }

    public boolean puedeAtacar() {
        for (EstadoUnidad estado : estados) {
            if (!estado.permiteAtacar()) {
                return false;
            }
        }
        return true;
    }
}
