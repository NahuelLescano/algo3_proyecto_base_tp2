package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.paneles.PanelAcciones;
import edu.fiuba.algo3.vistas.VistaTablero;
import javafx.scene.paint.Color;

public class ModoMover implements EstadoSeleccion {

    private final ControladorPartida controlador;
    private final Mech mech;

    public ModoMover(ControladorPartida controlador, Mech mech) {
        this.controlador = controlador;
        this.mech = mech;
    }

    @Override
    public void clickEnCasillaVacia(Casilla casilla) {
        controlador.ordenarMovimiento(mech, casilla.getPosicion());
        controlador.cambiarSeleccion(new MechSeleccionado(controlador, mech));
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
        controlador.informar("No podés moverte sobre un Vek. Presioná 'Atacar' si querés dispararle.");
    }

    @Override
    public void seleccionarMover() {
        controlador.informar("Ya estás en modo Movimiento. Elegí una casilla verde.");
    }

    @Override
    public void seleccionarAtacar() {
        controlador.cambiarSeleccion(new ModoAtacar(controlador, mech));
        controlador.informar("Modo Ataque: elegí una casilla naranja para disparar.");
    }

    @Override
    public void actualizarPanelAcciones(PanelAcciones panelAcciones) {
        panelAcciones.mostrarModoMoverActivo();
    }

    @Override
    public void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador) {
        vistaTablero.resaltarCasilla(mech.posicion(), Color.web("#1E88E5"));
        for (Casilla alcanzable : controlador.obtenerCasillasAlcanzables(mech)) {
            vistaTablero.resaltarCasilla(alcanzable.getPosicion(), Color.web("#43A047"));
        }
    }
}