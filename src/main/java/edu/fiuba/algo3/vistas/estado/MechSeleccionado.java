package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.PanelAcciones;
import edu.fiuba.algo3.vistas.VistaTablero;
import javafx.scene.paint.Color;

public class MechSeleccionado implements EstadoSeleccion {

    private final ControladorPartida controlador;
    private final Mech mech;

    public MechSeleccionado(ControladorPartida controlador, Mech mech) {
        this.controlador = controlador;
        this.mech = mech;
    }

    @Override
    public void clickEnCasillaVacia(Casilla casilla) {
        controlador.informar("Presioná 'Mover' o 'Atacar' antes de elegir una casilla.");
    }

    @Override
    public void clickEnMech(Mech otroMech, Casilla casilla) {
        if (otroMech == mech) {
            controlador.cambiarSeleccion(new SinSeleccion(controlador));
            controlador.informar("Selección cancelada.");
            return;
        }
        controlador.cambiarSeleccion(new MechSeleccionado(controlador, otroMech));
        controlador.informar("Otro Mech seleccionado. Elegí 'Mover' o 'Atacar'.");
    }

    @Override
    public void clickEnVek(Vek vek, Casilla casilla) {
        controlador.informar("Presioná 'Atacar' y luego seleccioná el objetivo.");
    }

    @Override
    public void seleccionarMover() {
        controlador.cambiarSeleccion(new ModoMover(controlador, mech));
        controlador.informar("Modo Movimiento: elegí una casilla verde para desplazar el Mech.");
    }

    @Override
    public void seleccionarAtacar() {
        controlador.cambiarSeleccion(new ModoAtacar(controlador, mech));
        controlador.informar("Modo Ataque: elegí una casilla naranja para disparar.");
    }

    @Override
    public void actualizarPanelAcciones(PanelAcciones panelAcciones) {
        panelAcciones.mostrarAccionesDeMech();
    }

    @Override
    public void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador) {
        vistaTablero.resaltarCasilla(mech.posicion(), Color.web("#1E88E5"));
    }
}