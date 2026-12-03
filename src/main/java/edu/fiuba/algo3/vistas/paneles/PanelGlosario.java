package edu.fiuba.algo3.vistas.paneles;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PanelGlosario extends ScrollPane {

    public PanelGlosario() {
        VBox contenido = new VBox(8);
        contenido.setPadding(new Insets(12));
        contenido.setStyle("-fx-background-color: #263238;");

        Label titulo = new Label("GLOSARIO TÁCTICO");
        titulo.setStyle("-fx-text-fill: #FFB300; -fx-font-size: 14px; -fx-font-weight: bold;");

        contenido.getChildren().addAll(
                titulo,
                crearSubtitulo("Terrenos"),
                crearFilaColor("#ECEFF1", "#1A1A1A", "", "Suelo: transitable"),
                crearFilaColor("#81D4FA", "#1A1A1A", "🌊", "Agua: hunde terrestres"),
                crearFilaColor("#AED581", "#1A1A1A", "☢️", "Ácido: duplica daño recibido"),
                crearFilaColor("#FFD54F", "#1A1A1A", "🏛️", "Edificio: Red Eléctrica"),
                crearFilaColor("#757575", "#FFFFFF", "⛰️", "Montaña: bloquea paso/tiro"),

                new Separator(),
                crearSubtitulo("Mechs (Aliados)"),
                crearFilaColor("#1565C0", "#FFFFFF", "🦾", "Combate: puño + empuje"),
                crearFilaColor("#1565C0", "#FFFFFF", "🤖", "Cañón: tiro recto + empuje"),
                crearFilaColor("#1565C0", "#FFFFFF", "🚀", "Artillero: volador, tiro curvo"),

                new Separator(),
                crearSubtitulo("Veks (Enemigos)"),
                crearFilaColor("#C62828", "#FFFFFF", "🕷️", "Saltador: golpe fuerte (2)"),
                crearFilaColor("#C62828", "#FFFFFF", "🐝", "Avispón: volador, golpe (1)"),
                crearFilaColor("#C62828", "#FFFFFF", "🪲", "Luciérnaga: ácido en línea"),

                new Separator(),
                crearSubtitulo("Indicadores"),
                crearFilaColor("#1E88E5", "#FFFFFF", "", "Azul: Mech seleccionado"),
                crearFilaColor("#43A047", "#FFFFFF", "", "Verde: moverse aquí"),
                crearFilaColor("#FB8C00", "#FFFFFF", "", "Naranja: atacar aquí"),
                crearFilaColor("#D32F2F", "#FFFFFF", "⚔", "Ataque Vek y orden (#1, #2)"),
                crearFilaColor("#6A1B9A", "#FFFFFF", "⚠", "Emergencia Vek próximo turno")
        );

        setContent(contenido);
        setFitToWidth(true);
        setPrefWidth(265);
        setStyle("-fx-background: #263238; -fx-border-color: #37474F;");
    }

    private Label crearSubtitulo(String texto) {
        Label subtitulo = new Label(texto);
        subtitulo.setStyle("-fx-text-fill: #90A4AE; -fx-font-size: 12px; -fx-font-weight: bold;");
        return subtitulo;
    }

    private HBox crearFilaColor(String colorFondo, String colorTexto, String simbolo, String descripcion) {
        Label insignia = new Label(simbolo);
        insignia.setMinSize(34, 28);
        insignia.setPrefSize(34, 28);
        insignia.setMaxSize(34, 28);
        insignia.setAlignment(Pos.CENTER);
        insignia.setStyle("-fx-background-color: " + colorFondo + "; -fx-text-fill: " + colorTexto
                + "; -fx-font-size: 16px; -fx-padding: 0; -fx-background-radius: 4;");

        Label texto = new Label(descripcion);
        texto.setStyle("-fx-text-fill: #ECEFF1; -fx-font-size: 11.5px;");
        texto.setWrapText(true);

        HBox fila = new HBox(8, insignia, texto);
        fila.setAlignment(Pos.CENTER_LEFT);
        return fila;
    }
}