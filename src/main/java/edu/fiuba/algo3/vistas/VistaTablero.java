package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.vistas.VistaCasilla;
import javafx.scene.layout.GridPane;

public class VistaTablero extends GridPane {

    private static final int DIMENSION = 8;
    private final Tablero tablero;
    private final VistaCasilla[][] celdas;

    public VistaTablero(Tablero tablero) {
        this.tablero = tablero;
        this.celdas = new VistaCasilla[DIMENSION][DIMENSION];

        for (int fila = 0; fila < DIMENSION; fila++) {
            for (int col = 0; col < DIMENSION; col++) {
                VistaCasilla vistaCasilla = new VistaCasilla();
                celdas[fila][col] = vistaCasilla;
                add(vistaCasilla, col, fila);
            }
        }
        actualizar();
    }

    public void actualizar() {
        for (int fila = 0; fila < DIMENSION; fila++) {
            for (int col = 0; col < DIMENSION; col++) {
                VistaCasilla vistaCasilla = celdas[fila][col];
                vistaCasilla.limpiar();
                tablero.buscarCasilla(new Posicion(fila, col)).dibujarEn(vistaCasilla);
            }
        }
    }
}