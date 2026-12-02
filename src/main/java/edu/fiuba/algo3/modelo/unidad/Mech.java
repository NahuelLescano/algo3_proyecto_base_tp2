package edu.fiuba.algo3.modelo.unidad;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.arma.Arma;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.estado.Sumergido;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;
import edu.fiuba.algo3.modelo.unidad.turno.Disponible;
import edu.fiuba.algo3.modelo.unidad.turno.EstadoTurnoMech;
import edu.fiuba.algo3.modelo.unidad.turno.MementoMech;
import edu.fiuba.algo3.modelo.unidad.avisos.*;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;
import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.modelo.excepciones.MovimientoInvalidoException;

public class Mech extends Unidad {
    private Arma arma;
    private EstadoTurnoMech estadoTurno;
    private List<Avisos> avisos = new ArrayList<>();
    private static final int RANGO_MOVIMIENTO = 3;

    public Mech(int vida, Arma arma, Desplazamiento desplazamiento) {
        super(vida);
        this.arma = arma;
        this.estadoTurno = new Disponible();
        asignarDesplazamiento(desplazamiento);
    }

    public void mover(Posicion destino, Tablero tablero, ControladorDeshacer controlador) {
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
        this.estadoTurno = new Disponible();
    }

    public void cambiarEstadoTurno(EstadoTurnoMech nuevoEstado) {
        this.estadoTurno = nuevoEstado;
    }

    public MementoMech crearMemento() {
        return new MementoMech(obtenerCasillaActual(), obtenerEstadosActuales());
    }

    public void restaurarDesdeMemento(MementoMech memento, Tablero tablero) {
        obtenerCasillaActual().desocupar();
        Casilla casillaAnterior = memento.getCasillaAnterior();
        tablero.colocarUnidad(this, casillaAnterior.getPosicion());
        reemplazarEstados(memento.getEstadosAnteriores());
    }

    public void ejecutarDesplazamiento(Casilla destino, Tablero tablero) {
    if (!calcularCasillasAlcanzables(tablero).contains(destino)) {
        throw new MovimientoInvalidoException("El destino está fuera del alcance de movimiento");
    }
        tablero.moverUnidad(this, destino.getPosicion());
    }

    public void iniciarAtaque(Casilla objetivo, Tablero tablero) {
        Posicion objetivoDeAtaque = objetivo.getPosicion();
        if (puedeAtacar()) {
            this.arma.atacar(tablero, this.posicion(), objetivoDeAtaque);
        }
    }

    @Override
    public void hundirse(){
        agregarEstado(new Sumergido());
    }

    public void agregarAviso(Avisos aviso){
        avisos.add(aviso);
    }

    @Override 
    public void morir(){
        super.morir();
        avisos.forEach(Avisos::avisar);
    }
    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        arma.dibujarMech(renderizador, this);
    }

    public List<Casilla> obtenerCasillasAlcanzables(Tablero tablero) {
        return this.estadoTurno.obtenerCasillasAlcanzables(this, tablero);
    }

    public List<Casilla> obtenerObjetivosValidos(Tablero tablero) {
        return this.estadoTurno.obtenerObjetivosValidos(this, tablero);
    }

    public List<Casilla> calcularCasillasAlcanzables(Tablero tablero) {
        return super.calcularCasillasAlcanzables(tablero, RANGO_MOVIMIENTO);
    }

    public List<Casilla> calcularObjetivosValidos(Tablero tablero) {
        return this.arma.objetivosValidos(tablero, this.posicion());
    }

    @Override
    public void alSerClickeada(Casilla casilla, ManejadorClickCasilla manejador) {
        manejador.clickEnMech(this, casilla);
    }

    
    @Override
    public void agregarSiEsMechA(List<Posicion> posiciones){
        posiciones.add(posicion());
    }
}
