package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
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
        if (controlador.esObjetivoValido(mech, casilla)) {
            controlador.ordenarAtaque(mech, casilla.getPosicion());
            controlador.cambiarSeleccion(new SinSeleccion(controlador));
            return;
        }
        controlador.ordenarMovimiento(mech, casilla.getPosicion());
    }

    @Override
    public void clickEnMech(Mech otroMech, Casilla casilla) {
        if (otroMech == mech) {
            controlador.cambiarSeleccion(new SinSeleccion(controlador));
            controlador.informar("Selección cancelada.");
            return;
        }
        controlador.cambiarSeleccion(new MechSeleccionado(controlador, otroMech));
        controlador.informar("Nuevo Mech seleccionado.");
    }

    @Override
    public void clickEnVek(Vek vek, Casilla casilla) {
        controlador.ordenarAtaque(mech, casilla.getPosicion());
        controlador.cambiarSeleccion(new SinSeleccion(controlador));
    }

    @Override
    public void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador) {
        vistaTablero.resaltarCasilla(mech.posicion(), Color.web("#1E88E5"));

        for (Casilla alcanzable : controlador.obtenerCasillasAlcanzables(mech)) {
            vistaTablero.resaltarCasilla(alcanzable.getPosicion(), Color.web("#43A047"));
        }
        for (Casilla objetivo : controlador.obtenerObjetivosValidos(mech)) {
            vistaTablero.resaltarCasilla(objetivo.getPosicion(), Color.web("#FB8C00"));
        }
    }
}