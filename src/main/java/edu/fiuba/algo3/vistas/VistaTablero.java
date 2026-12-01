package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.partida.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.partida.PuntoEmergencia;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.vistas.estado.ControladorPartida;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.util.List;

public class VistaTablero extends GridPane {

    private static final int DIMENSION = 8;
    private final Juego juego;
    private final VistaCasilla[][] celdas;

    public VistaTablero(Juego juego) {
        this.juego = juego;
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

    public void conectarControlador(ControladorPartida controlador) {
        for (int fila = 0; fila < DIMENSION; fila++) {
            for (int col = 0; col < DIMENSION; col++) {
                Posicion posicion = new Posicion(fila, col);
                celdas[fila][col].setOnMouseClicked(e -> controlador.alHacerClicEnCasilla(posicion));
            }
        }
    }

    public void actualizar() {
        for (int fila = 0; fila < DIMENSION; fila++) {
            for (int col = 0; col < DIMENSION; col++) {
                VistaCasilla vistaCasilla = celdas[fila][col];
                vistaCasilla.limpiar();
                juego.getTablero().buscarCasilla(new Posicion(fila, col)).dibujarEn(vistaCasilla);
            }
        }
        dibujarEmergencias();
        dibujarAtaquesAnunciados();
    }

    private void dibujarEmergencias() {
        for (PuntoEmergencia punto : juego.getPuntosEmergencia()) {
            Posicion pos = punto.getPosicion();
            celdas[pos.getFila()][pos.getColumna()].marcarPuntoEmergencia();
        }
    }

    private void dibujarAtaquesAnunciados() {
        List<AtaqueAnunciado> ataques = juego.getAtaquesAnunciados();
        for (int i = 0; i < ataques.size(); i++) {
            int orden = i + 1;
            for (Posicion posAfectada : ataques.get(i).obtenerPosicionesAfectadas(juego.getTablero())) {
                celdas[posAfectada.getFila()][posAfectada.getColumna()].marcarAtaqueAnunciado(orden);
            }
        }
    }

    public void resaltarCasilla(Posicion pos, Color color) {
        celdas[pos.getFila()][pos.getColumna()].resaltar(color);
    }
}