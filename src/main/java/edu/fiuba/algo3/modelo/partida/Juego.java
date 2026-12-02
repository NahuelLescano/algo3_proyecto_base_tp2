package edu.fiuba.algo3.modelo.partida;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;
import edu.fiuba.algo3.modelo.unidad.ia.*;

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
    private ReglaDeComportamiento ia;
    private Random random;

    public Juego(Tablero tablero, RedElectrica redElectrica, List<Mech> mechs,
                 List<CondicionDeFin> condiciones, ContadorDeTurnos turnos, ReglaDeComportamiento ia, Random random) {
        this.tablero = tablero;
        this.redElectrica = redElectrica;
        this.mechs = mechs;
        this.turnos = turnos;

        this.veks = new ArrayList<>();
        this.ataquesAnunciados = new ArrayList<>();
        this.puntosEmergencia = new ArrayList<>();
        this.controladorDeshacer = new ControladorDeshacer();

        this.estadoPartida = new EnCurso();
        this.faseActual = new FaseVek();
        this.ia = ia;
        this.random = random;

        tablero.registrarObservadorEnEdificios(redElectrica);
        for (Mech mech : mechs) {
            tablero.colocarUnidad(mech, tablero.sueloLibreAlAzar(random));
        }

        condiciones.forEach(condicion -> condicion.vigilarPara(this));
    }

    // --- Gestión de fases ---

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

    void finalizarFaseEnCurso() {
        faseActual.finalizarFaseJugador(this);
    }

    public String getNombreFaseActual() {
        return faseActual.obtenerNombre();
    }
    public void clickEnCasilla(Posicion posicion, ManejadorClickCasilla manejador) {
        tablero.buscarCasilla(posicion).alSerClickeada(manejador);
    }

    // --- Acciones del jugador ---

    public void moverMech(Mech mech, Posicion destino) {
        estadoPartida.moverMech(faseActual, mech, destino, tablero, controladorDeshacer);
    }

    public void atacarConMech(Mech mech, Posicion objetivo) {
        estadoPartida.atacarConMech(faseActual, mech, objetivo, tablero, controladorDeshacer);
    }

    public void deshacerMovimiento() {
        estadoPartida.deshacerMovimiento(faseActual, tablero, controladorDeshacer);
    }

    // --- Gestión de unidades ---

    public void agregarVek(Vek vek) {
        veks.add(vek);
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
            if (vek.getVidaActual() > 0) {
                vivos.add(vek);
            }
        }
        return vivos;
    }

    public List<Mech> getMechsVivos() {
        List<Mech> vivos = new ArrayList<>();
        for (Mech mech : mechs) {
            if (mech.getVidaActual() > 0) {
                vivos.add(mech);
            }
        }
        return vivos;
    }

    // --- Ataques anunciados ---

    public void agregarAtaqueAnunciado(AtaqueAnunciado ataque) {
        ataquesAnunciados.add(ataque);
    }

    public List<AtaqueAnunciado> getAtaquesAnunciados() {
        return ataquesAnunciados;
    }

    public void limpiarAtaquesAnunciados() {
        ataquesAnunciados.clear();
    }

    // --- Emergencia ---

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

    // --- Mechs: turno ---

    public void reiniciarTurnosDeMechs() {
        mechs.forEach(Mech::reiniciarTurno);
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
    public List<Casilla> obtenerCasillasAlcanzables(Mech mech) {
        return estadoPartida.obtenerCasillasAlcanzables(faseActual, mech, tablero);
    }

    public List<Casilla> obtenerObjetivosValidos(Mech mech) {
        return estadoPartida.obtenerObjetivosValidos(faseActual, mech, tablero);
    }

    public void generarVeksIniciales(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            Vek vek = crearVekAlAzar();
            Posicion pos = tablero.sueloLibreAlAzar(random);
            tablero.colocarUnidad(vek, pos);
            agregarVek(vek);
        }
    }
    public void verificarFinDePartida(ManejadorFinDePartida manejador) {
        estadoPartida.notificarSiFinalizo(manejador);
    }

    private Vek crearVekAlAzar() {
        VekFactory fabrica = new VekFactory();
        int tipo = random.nextInt(3);
        switch (tipo) {
            case 0:
                return fabrica.crearLuciernaga();
            case 1:
                return  fabrica.crearSaltador();
            default:
                return fabrica.crearAvispon();
        }
    }
    public void generarPuntosEmergencia(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            Posicion pos = tablero.sueloLibreAlAzar(random);
            Vek vek = crearVekAlAzar();
            agregarPuntoEmergencia(new PuntoEmergencia(pos, vek));
        }
    }

    public void hacerActuar(Vek vek) {
        ia.resolver(vek, this);
    }
}