package edu.fiuba.algo3.modelo.partida;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;

public class Juego {
    private Tablero tablero;
    private RedElectrica redElectrica;
    private EstadoPartida estadoPartida;
    private FaseDeTurno faseActual;
    private List<Mech> mechs;
    private List<Vek> veks;
    private List<AtaqueAnunciado> ataquesAnunciados;
    private List<PuntoEmergencia> puntosEmergencia;
    private ControladorDeshacer controladorDeshacer;
    private ContadorDeTurnos turnos;

    public Juego(Tablero tablero, RedElectrica redElectrica, List<Mech> mechs,
            List<CondicionDeFin> condiciones, ContadorDeTurnos turnos, Random random) {
        this.tablero = tablero;
        this.redElectrica = redElectrica;
        this.mechs = new ArrayList<>(mechs);
        this.turnos = turnos;

        this.veks = new ArrayList<>();
        this.ataquesAnunciados = new ArrayList<>();
        this.puntosEmergencia = new ArrayList<>();
        this.controladorDeshacer = new ControladorDeshacer();

        this.estadoPartida = new EnCurso();
        this.faseActual = new FaseVek();

        tablero.registrarObservadorEnEdificios(redElectrica);
        for (Mech mech : this.mechs) {
            tablero.colocarUnidad(mech, tablero.sueloLibreAlAzar(random));
        }
        condiciones.forEach(condicion -> condicion.vigilarPara(this));
    }

    public void cambiarFase(FaseDeTurno nuevaFase) {
        this.faseActual = nuevaFase;
    }

    public void cambiarEstadoDePartida(EstadoPartida nuevoEstado) {
        this.estadoPartida = estadoPartida.cambiarA(nuevoEstado);
    }

    public void ejecutarFaseActual() {
        estadoPartida.ejecutar(faseActual, this);
    }

    public void finalizarFaseJugador() {
        estadoPartida.finalizarFaseJugador(this);
    }

    // --- Gestión de unidades ---

    public void agregarVek(Vek vek) {
        veks.add(vek);
    }

    public void agregarMech(Mech mech) {
        mechs.add(mech);
    }

    public List<Mech> getMechs() {
        return mechs;
    }

    public List<Vek> getVeks() {
        return veks;
    }

    public List<Vek> getVeksVivos() {
        List<Vek> vivos = new ArrayList<>();
        for (Vek vek : veks) {
            if (vek.estaVivo()) {
                vivos.add(vek);
            }
        }
        return vivos;
    }

    public List<Mech> getMechsVivos() {
        List<Mech> vivos = new ArrayList<>();
        for (Mech mech : mechs) {
            if (mech.estaVivo()) {
                vivos.add(mech);
            }
        }
        return vivos;
    }

    public void agregarAtaqueAnunciado(AtaqueAnunciado ataque) {
        ataquesAnunciados.add(ataque);
    }

    public List<AtaqueAnunciado> getAtaquesAnunciados() {
        return ataquesAnunciados;
    }

    public void limpiarAtaquesAnunciados() {
        ataquesAnunciados.clear();
    }

    public void agregarPuntoEmergencia(PuntoEmergencia punto) {
        puntosEmergencia.add(punto);
    }

    public List<PuntoEmergencia> getPuntosEmergencia() {
        return puntosEmergencia;
    }

    public void limpiarPuntosEmergencia() {
        puntosEmergencia.clear();
    }

    // --- Turnos ---

    public int getTurnoActual() {
        return turnos.getActual();
    }

    public int getTurnosTotales() {
        return turnos.getTotal();
    }

    public void avanzarTurno() {
        turnos.avanzar();
    }

    public void reiniciarTurnosDeMechs() {
        for (Mech mech : mechs) {
            if (mech.estaVivo()) {
                mech.reiniciarTurno();
            }
        }
    }

    public void iniciarAtaque(Mech mech, Casilla objetivo) {
        mech.iniciarAtaque(objetivo, tablero);
    }

    // --- Acceso a componentes ---

    public Tablero getTablero() {
        return tablero;
    }

    public int getRedElectrica() {
        return redElectrica.getEnergia();
    }

    public ControladorDeshacer getControladorDeshacer() {
        return controladorDeshacer;
    }

    public boolean estaEnCurso() {
        return estadoPartida.estaEnCurso();
    }
}
