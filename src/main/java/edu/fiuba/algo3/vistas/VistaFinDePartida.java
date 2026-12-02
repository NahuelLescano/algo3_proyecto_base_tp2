package edu.fiuba.algo3.vistas;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VistaFinDePartida extends VBox {

    private VistaFinDePartida(String icono, String titulo, String subtitulo, String detalle,
                              String colorBorde, String colorTitulo, Runnable alReiniciar) {
        setSpacing(16);
        setPadding(new Insets(32, 40, 32, 40));
        setAlignment(Pos.CENTER);
        setMaxSize(440, 320);
        setStyle("-fx-background-color: #263238; -fx-border-color: " + colorBorde
                + "; -fx-border-width: 3; -fx-background-radius: 10; -fx-border-radius: 10;");

        Label lblIcono = new Label(icono);
        lblIcono.setStyle("-fx-font-size: 44px;");

        Label lblTitulo = new Label(titulo);
        lblTitulo.setStyle("-fx-text-fill: " + colorTitulo + "; -fx-font-size: 26px; -fx-font-weight: bold;");

        Label lblSubtitulo = new Label(subtitulo);
        lblSubtitulo.setStyle("-fx-text-fill: #ECEFF1; -fx-font-size: 15px; -fx-font-weight: bold;");
        lblSubtitulo.setWrapText(true);

        Label lblDetalle = new Label(detalle);
        lblDetalle.setStyle("-fx-text-fill: #B0BEC5; -fx-font-size: 13px;");
        lblDetalle.setWrapText(true);

        Button btnReiniciar = crearBoton("Nueva Partida", "#1565C0");
        btnReiniciar.setOnAction(e -> alReiniciar.run());

        Button btnSalir = crearBoton("Salir", "#B71C1C");
        btnSalir.setOnAction(e -> Platform.exit());

        HBox botones = new HBox(16, btnReiniciar, btnSalir);
        botones.setAlignment(Pos.CENTER);
        botones.setPadding(new Insets(10, 0, 0, 0));

        getChildren().addAll(lblIcono, lblTitulo, lblSubtitulo, lblDetalle, botones);
    }

    public static VistaFinDePartida victoria(int energiaRestante, int mechsVivos,
                                             int turnosTotales, Runnable alReiniciar) {
        String detalle = String.format("Turnos sobrevividos: %d / %d  |  Red Eléctrica: %d  |  Mechs activos: %d",
                turnosTotales, turnosTotales, energiaRestante, mechsVivos);
        return new VistaFinDePartida(
                "🏆",
                "¡VICTORIA!",
                "La ciudad resistió la invasión Vek.",
                detalle,
                "#FFB300",
                "#FFD54F",
                alReiniciar
        );
    }

    public static VistaFinDePartida derrota(int energiaRestante, int turnoAlcanzado,
                                            int turnosTotales, Runnable alReiniciar) {
        String motivo = energiaRestante <= 0
                ? "La Red Eléctrica quedó sin energía."
                : "Todos los Mechs fueron destruidos en combate.";
        String detalle = String.format("Turno alcanzado: %d / %d  |  Red Eléctrica restante: %d",
                Math.min(turnoAlcanzado, turnosTotales), turnosTotales, energiaRestante);
        return new VistaFinDePartida(
                "💥",
                "DERROTA",
                motivo,
                detalle,
                "#D32F2F",
                "#EF5350",
                alReiniciar
        );
    }

    private Button crearBoton(String texto, String colorFondo) {
        Button boton = new Button(texto);
        boton.setMinSize(140, 38);
        boton.setStyle("-fx-background-color: " + colorFondo
                + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;");
        return boton;
    }
}