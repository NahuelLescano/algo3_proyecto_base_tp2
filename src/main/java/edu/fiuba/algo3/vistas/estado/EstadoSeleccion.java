package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.vistas.VistaTablero;

public interface EstadoSeleccion extends ManejadorClickCasilla {
    void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador);
}