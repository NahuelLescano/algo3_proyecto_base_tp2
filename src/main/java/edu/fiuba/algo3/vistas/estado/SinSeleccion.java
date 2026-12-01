package edu.fiuba.algo3.vistas.estado;


import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.VistaTablero;

public class SinSeleccion implements EstadoSeleccion {

    private final ControladorPartida controlador;

    public SinSeleccion(ControladorPartida controlador) {
        this.controlador = controlador;
    }

    @Override
    public void clickEnCasillaVacia(Casilla casilla) {
        controlador.informar("Seleccioná uno de tus Mechs para moverlo o atacar.");
    }

    @Override
    public void clickEnMech(Mech mech, Casilla casilla) {
        controlador.cambiarSeleccion(new MechSeleccionado(controlador, mech));
        controlador.informar("Mech seleccionado. Elegí una casilla verde para mover o naranja para atacar.");
    }

    @Override
    public void clickEnVek(Vek vek, Casilla casilla) {
        controlador.informar("Vek enemigo (Vida: " + vek.getVidaActual() + "). Seleccioná un Mech para enfrentarlo.");
    }

    @Override
    public void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador) {
        // Sin selección activa
    }
}