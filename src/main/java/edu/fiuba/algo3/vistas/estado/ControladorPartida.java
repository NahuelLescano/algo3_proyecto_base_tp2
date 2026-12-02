package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.partida.ManejadorFinDePartida;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.vistas.VistaFinDePartida;
import edu.fiuba.algo3.vistas.VistaPartida;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

import java.util.List;

public class ControladorPartida implements ManejadorFinDePartida {

    private static final Duration PAUSA_ENTRE_FASES = Duration.seconds(2);

    private final Juego juego;
    private final VistaPartida vistaPartida;
    private final Runnable alReiniciar;
    private EstadoSeleccion estadoSeleccion;
    private EstadoFlujo estadoFlujo;
    private PauseTransition pausaActual;

    public ControladorPartida(Juego juego, VistaPartida vistaPartida, Runnable alReiniciar) {
        this.juego = juego;
        this.vistaPartida = vistaPartida;
        this.alReiniciar = alReiniciar;
        this.estadoSeleccion = new SinSeleccion(this);
        this.estadoFlujo = new FlujoEnCurso();

        vistaPartida.getVistaTablero().conectarControlador(this);
        vistaPartida.getPanelAcciones().conectarControlador(this);
    }

    public void iniciar() {
        avanzarFasesAutomaticasHastaJugador();
    }

    public void alHacerClicEnCasilla(Posicion posicion) {
        try {
            juego.clickEnCasilla(posicion, estadoSeleccion);
        } catch (AccionInvalidaException e) {
            vistaPartida.getPanelInfo().mostrarAdvertencia(e.getMessage());
        }
        refrescar();
    }

    public void ordenarMovimiento(Mech mech, Posicion destino) {
        juego.moverMech(mech, destino);
        informar("Mech movido. Podés atacar con él o seleccionar otro Mech.");
    }

    public void ordenarAtaque(Mech mech, Posicion objetivo) {
        juego.atacarConMech(mech, objetivo);
        informar("Ataque ejecutado.");
    }

    public void alPresionarDeshacer() {
        try {
            juego.deshacerMovimiento();
            this.estadoSeleccion = new SinSeleccion(this);
            informar("Movimiento deshecho.");
        } catch (AccionInvalidaException e) {
            vistaPartida.getPanelInfo().mostrarAdvertencia(e.getMessage());
        }
        refrescar();
    }

    public void alPresionarFinalizarTurno() {
        try {
            juego.finalizarFaseJugador();
            this.estadoSeleccion = new SinSeleccion(this);
            refrescar();
            avanzarFasesAutomaticasHastaJugador();
        } catch (AccionInvalidaException e) {
            vistaPartida.getPanelInfo().mostrarAdvertencia(e.getMessage());
        }
    }

    public void cambiarSeleccion(EstadoSeleccion nuevaSeleccion) {
        this.estadoSeleccion = nuevaSeleccion;
    }

    public void informar(String mensaje) {
        vistaPartida.getPanelInfo().mostrarMensaje(mensaje);
    }

    public List<Casilla> obtenerCasillasAlcanzables(Mech mech) {
        return juego.obtenerCasillasAlcanzables(mech);
    }

    public List<Casilla> obtenerObjetivosValidos(Mech mech) {
        return juego.obtenerObjetivosValidos(mech);
    }

    public boolean esObjetivoValido(Mech mech, Casilla casilla) {
        return juego.obtenerObjetivosValidos(mech).contains(casilla);
    }

    private void avanzarFasesAutomaticasHastaJugador() {
        estadoFlujo.avanzar();
    }

    private void ejecutarPasoAutomatico() {
        String faseActual = juego.getNombreFaseActual();

        if ("Fase del Jugador".equals(faseActual)) {
            juego.ejecutarFaseActual();
            vistaPartida.getPanelAcciones().habilitarControlesJugador();
            informar("Tu turno: seleccioná un Mech para mover o atacar.");
            refrescar();
            return;
        }

        vistaPartida.getPanelAcciones().deshabilitarControlesJugador();
        informar("Ejecutando " + faseActual + "...");
        refrescar();

        pausaActual = new PauseTransition(PAUSA_ENTRE_FASES);
        pausaActual.setOnFinished(evento -> {
            juego.ejecutarFaseActual();
            juego.verificarFinDePartida(this);
            avanzarFasesAutomaticasHastaJugador();
        });
        pausaActual.play();
    }

    private void refrescar() {
        vistaPartida.getVistaTablero().actualizar();
        vistaPartida.getPanelRedElectrica().actualizar(juego.getRedElectrica());
        vistaPartida.getPanelInfo().actualizarEstado(
                juego.getNombreFaseActual(),
                juego.getTurnoActual(),
                juego.getTurnosTotales()
        );
        juego.getControladorDeshacer().actualizarVista(vistaPartida.getPanelAcciones());
        estadoSeleccion.actualizarPanelAcciones(vistaPartida.getPanelAcciones());
        estadoSeleccion.resaltarEn(vistaPartida.getVistaTablero(), this);
        juego.verificarFinDePartida(this);
    }

    @Override
    public void alGanar() {
        detenerFlujo();
        vistaPartida.mostrarFinDePartida(VistaFinDePartida.victoria(
                juego.getRedElectrica(),
                juego.getMechsVivos().size(),
                juego.getTurnosTotales(),
                alReiniciar
        ));
    }

    @Override
    public void alPerder() {
        detenerFlujo();
        vistaPartida.mostrarFinDePartida(VistaFinDePartida.derrota(
                juego.getRedElectrica(),
                juego.getTurnoActual(),
                juego.getTurnosTotales(),
                alReiniciar
        ));
    }

    private void detenerFlujo() {
        this.estadoFlujo = new FlujoFinalizado();
        if (pausaActual != null) {
            pausaActual.stop();
        }
        vistaPartida.getPanelAcciones().deshabilitarControlesJugador();
    }

    private interface EstadoFlujo {
        void avanzar();
    }

    private class FlujoEnCurso implements EstadoFlujo {
        @Override
        public void avanzar() {
            ejecutarPasoAutomatico();
        }
    }

    private static class FlujoFinalizado implements EstadoFlujo {
        @Override
        public void avanzar() {
            // La partida finalizó: no se programan nuevas transiciones
        }
    }
    public void alPresionarMover() {
        estadoSeleccion.seleccionarMover();
        refrescar();
    }

    public void alPresionarAtacar() {
        estadoSeleccion.seleccionarAtacar();
        refrescar();
    }
}