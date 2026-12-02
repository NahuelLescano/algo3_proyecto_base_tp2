package edu.fiuba.algo3.vistas;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PanelInfo extends VBox {

    private final Label etiquetaTurno;
    private final Label etiquetaFase;
    private final Label etiquetaMensaje;

    public PanelInfo() {
        setSpacing(6);
        setPadding(new Insets(10, 14, 10, 14));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #263238;");

        this.etiquetaTurno = new Label("Turno: 1 / 5");
        etiquetaTurno.setStyle("-fx-text-fill: #ECEFF1; -fx-font-size: 15px; -fx-font-weight: bold;");

        this.etiquetaFase = new Label("Fase Vek");
        etiquetaFase.setStyle("-fx-background-color: #FFB300; -fx-text-fill: #1A1A1A; "
                + "-fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 3 12; -fx-background-radius: 4;");

        HBox barraSuperior = new HBox(20, etiquetaTurno, etiquetaFase);
        barraSuperior.setAlignment(Pos.CENTER);

        this.etiquetaMensaje = new Label("Preparando turno...");
        etiquetaMensaje.setStyle("-fx-text-fill: #CFD8DC; -fx-font-size: 13px;");
        etiquetaMensaje.setWrapText(true);

        getChildren().addAll(barraSuperior, etiquetaMensaje);
    }

    public void actualizarEstado(String nombreFase, int turnoActual, int turnosTotales) {
        int turnoVisible = Math.min(turnoActual, turnosTotales);
        etiquetaTurno.setText("Turno: " + turnoVisible + " / " + turnosTotales);
        etiquetaFase.setText(nombreFase);
    }

    public void mostrarMensaje(String mensaje) {
        etiquetaMensaje.setStyle("-fx-text-fill: #CFD8DC; -fx-font-size: 13px;");
        etiquetaMensaje.setText(mensaje);
    }

    public void mostrarAdvertencia(String mensaje) {
        etiquetaMensaje.setStyle("-fx-text-fill: #FFAB91; -fx-font-size: 13px; -fx-font-weight: bold;");
        etiquetaMensaje.setText(mensaje);
    }
}
