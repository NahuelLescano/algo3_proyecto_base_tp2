package edu.fiuba.algo3.modelo.unidad;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.arma.Arma;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.MovimientoInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.avisos.Avisos;
import edu.fiuba.algo3.modelo.unidad.estado.Sumergido;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;
import edu.fiuba.algo3.modelo.unidad.turno.Disponible;
import edu.fiuba.algo3.modelo.unidad.turno.EstadoTurnoMech;
import edu.fiuba.algo3.modelo.unidad.turno.MementoMech;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class Mech extends Unidad {
    private static final int MOVIMIENTO = 3;

    private Arma arma;
    private EstadoTurnoMech estadoTurno;
    private List<Avisos> avisos = new ArrayList<>();

    public Mech(int vida, Arma arma, Desplazamiento desplazamiento) {
        super(vida, MOVIMIENTO, desplazamiento);
        this.arma = arma;
        this.estadoTurno = new Disponible();
    }

    public void mover(Posicion destino, Tablero tablero, ControladorDeshacer controlador) {
        if (!puedeMoverseA(destino, tablero)) {
            throw new MovimientoInvalidoException("El destino está fuera del alcance del Mech.");
        }
        Casilla casillaDestino = tablero.buscarCasilla(destino);
        this.estadoTurno.mover(this, casillaDestino, tablero, controlador);
    }

    public void atacar(Posicion objetivo, Tablero tablero, ControladorDeshacer controlador) {
        Casilla casillaObjetivo = tablero.buscarCasilla(objetivo);
        this.estadoTurno.atacar(this, casillaObjetivo, tablero, controlador);
    }

    public void deshacerMovimiento(Tablero tablero) {
        this.estadoTurno.deshacerMovimiento(this, tablero);
    }

    public void reiniciarTurno() {
        if (estaVivo()) {
            this.estadoTurno = new Disponible();
        }
    }

    public void cambiarEstadoTurno(EstadoTurnoMech nuevoEstado) {
        this.estadoTurno = nuevoEstado;
    }

    public MementoMech crearMemento() {
        return new MementoMech(obtenerCasillaActual(), obtenerEstadosActuales());
    }

    public void restaurarDesdeMemento(MementoMech memento, Tablero tablero) {
        obtenerCasillaActual().desocupar();
        memento.getCasillaAnterior().ocupar(this);
        reemplazarEstados(memento.getEstadosAnteriores());
    }

    public void ejecutarDesplazamiento(Casilla destino, Tablero tablero) {
        destino.ocupar(this);
    }

    public void iniciarAtaque(Casilla objetivo, Tablero tablero) {
        if (puedeAtacar()) {
            this.arma.atacar(tablero, obtenerCasillaActual(), objetivo);
        }
    }

    @Override
    public boolean esMech() {
        return true;
    }

    @Override
    public void hundirse() {
        agregarEstado(new Sumergido());
    }

    public void agregarAviso(Avisos aviso) {
        avisos.add(aviso);
    }

    @Override
    public void morir() {
        super.morir();
        avisos.forEach(Avisos::avisar);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        arma.dibujarMech(renderizador, this);
    }
}
