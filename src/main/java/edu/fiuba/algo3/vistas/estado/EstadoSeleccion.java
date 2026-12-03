package edu.fiuba.algo3.vistas.estado;

import edu.fiuba.algo3.modelo.casilla.ManejadorClickCasilla;
import edu.fiuba.algo3.vistas.paneles.PanelAcciones;
import edu.fiuba.algo3.vistas.VistaTablero;

public interface EstadoSeleccion extends ManejadorClickCasilla {
    void seleccionarMover();
    void seleccionarAtacar();
    void actualizarPanelAcciones(PanelAcciones panelAcciones);
    void resaltarEn(VistaTablero vistaTablero, ControladorPartida controlador);
}