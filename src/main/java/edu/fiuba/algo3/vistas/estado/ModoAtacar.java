package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.paneles.PanelAcciones;
import edu.fiuba.algo3.vistas.VistaTablero;
import javafx.scene.paint.Color;

public class ModoAtacar implements EstadoSeleccion {

    private final ControladorPartida controlador;
    private final Mech mech;

    public ModoAtacar(ControladorPartida controlador, Mech mech) {
        this.controlador = controlador;
        this.mech = mech;
    }

    @Override
    public void clickEnCasillaVacia(Casilla casilla) {
        controlador.ordenarAtaque(mech, casilla.getPosicion());
        controlador.cambiarSeleccion(new SinSeleccion(controlador));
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
        controlador.ordenarAtaque(mech, casilla.getPosicion());
        controlador.cambiarSeleccion(new SinSeleccion(controlador));
    }

    @Override
    public void seleccionarMover() {
        controlador.cambiarSeleccion(new ModoMover(controlador, mech));
        controlador.informar("Modo Movimiento: elegí una casilla verde para desplazar el Mech.");
    }

    @Override
    public void seleccionarAtacar() {
        controlador.informar("Ya estás en modo Ataque. Elegí una casilla naranja.");
    }

    @Override
    public void actualizarPanelAcciones(PanelAcciones panelAcciones) {
        panelAcciones.mostrarModoAtacarActivo();
    }

    @Override
    public void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador) {
        vistaTablero.resaltarCasilla(mech.posicion(), Color.web("#1E88E5"));
        for (Casilla objetivo : controlador.obtenerObjetivosValidos(mech)) {
            vistaTablero.resaltarCasilla(objetivo.getPosicion(), Color.web("#FB8C00"));
        }
    }
}