package edu.fiuba.algo3.vistas;

import java.io.InputStream;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

public class VistaMenuPrincipal extends VBox {

    public VistaMenuPrincipal(Runnable alJugar) {
        setSpacing(28);
        setPadding(new Insets(40));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #1C2529;");

        Node logo = crearLogo();

        Button botonJugar = crearBoton("JUGAR", "#1565C0", "#1E88E5");
        botonJugar.setOnAction(e -> alJugar.run());

        Button botonSalir = crearBoton("SALIR", "#B71C1C", "#D32F2F");
        botonSalir.setOnAction(e -> Platform.exit());

        VBox contenedorBotones = new VBox(16, botonJugar, botonSalir);
        contenedorBotones.setAlignment(Pos.CENTER);
        contenedorBotones.setPadding(new Insets(12, 0, 0, 0));

        getChildren().addAll(logo, contenedorBotones);
    }

    private Node crearLogo() {
        InputStream recursoLogo = getClass().getResourceAsStream("/logo.png");
        if (recursoLogo != null) {
            ImageView imagenLogo = new ImageView(new Image(recursoLogo));
            imagenLogo.setFitWidth(420);
            imagenLogo.setPreserveRatio(true);
            return imagenLogo;
        }

        VBox emblema = new VBox(10);
        emblema.setAlignment(Pos.CENTER);
        emblema.setPadding(new Insets(28, 48, 28, 48));
        emblema.setMaxWidth(520);
        emblema.setStyle("-fx-background-color: #263238; -fx-border-color: #FFB300; "
                + "-fx-border-width: 3; -fx-background-radius: 12; -fx-border-radius: 12;");

        Label icono = new Label("🤖  🛡️  🕷️");
        icono.setStyle("-fx-font-size: 38px;");

        Label titulo = new Label("INTO THE BREACH");
        titulo.setStyle("-fx-text-fill: #FFD54F; -fx-font-size: 36px; -fx-font-weight: bold;");

        Label subtitulo = new Label("DEFENSA TÁCTICA DE LA RED ELÉCTRICA");
        subtitulo.setStyle("-fx-text-fill: #90A4AE; -fx-font-size: 13px; -fx-font-weight: bold;");

        emblema.getChildren().addAll(icono, titulo, subtitulo);
        return emblema;
    }

    private Button crearBoton(String texto, String colorNormal, String colorHover) {
        Button boton = new Button(texto);
        boton.setMinSize(220, 46);
        String estiloNormal = estiloBoton(colorNormal);
        String estiloHover = estiloBoton(colorHover) + " -fx-border-color: #FFD54F; -fx-border-width: 2;";

        boton.setStyle(estiloNormal);
        boton.setOnMouseEntered(e -> boton.setStyle(estiloHover));
        boton.setOnMouseExited(e -> boton.setStyle(estiloNormal));
        return boton;
    }

    private String estiloBoton(String colorFondo) {
        return "-fx-background-color: " + colorFondo
                + "; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; "
                + "-fx-background-radius: 6; -fx-border-radius: 6; -fx-cursor: hand;";
    }
}