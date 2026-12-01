package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.vistas.estado.ControladorPartida;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class PanelAcciones extends HBox implements VistaDeshacer {

    private final Button botonDeshacer;
    private final Button botonFinalizarTurno;
    private final Button botonSalir;

    public PanelAcciones() {
        setSpacing(14);
        setPadding(new Insets(12));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #263238;");

        this.botonDeshacer = crearBoton("Deshacer Movimiento", "#455A64");
        this.botonFinalizarTurno = crearBoton("Finalizar Turno", "#2E7D32");
        this.botonSalir = crearBoton("Salir", "#B71C1C");

        this.botonSalir.setOnAction(e -> Platform.exit());

        getChildren().addAll(botonDeshacer, botonFinalizarTurno, botonSalir);
    }

    private Button crearBoton(String texto, String colorFondo) {
        Button boton = new Button(texto);
        boton.setMinSize(130, 36);
        boton.setStyle("-fx-background-color: " + colorFondo
                + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;");
        return boton;
    }

    public void conectarControlador(ControladorPartida controlador) {
        botonDeshacer.setOnAction(e -> controlador.alPresionarDeshacer());
        botonFinalizarTurno.setOnAction(e -> controlador.alPresionarFinalizarTurno());
    }

    public void habilitarDeshacer() {
        botonDeshacer.setDisable(false);
        botonDeshacer.setText("Deshacer Movimiento (Disponible)");
    }

    public void deshabilitarDeshacer() {
        botonDeshacer.setDisable(true);
        botonDeshacer.setText("Deshacer Movimiento (No disponible)");
    }

    public void habilitarControlesJugador() {
        botonFinalizarTurno.setDisable(false);
    }

    public void deshabilitarControlesJugador() {
        botonFinalizarTurno.setDisable(true);
        deshabilitarDeshacer();
    }
}