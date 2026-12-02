package edu.fiuba.algo3.vistas;

import javafx.scene.control.Button;

public class BotonMusica extends Button {

    public BotonMusica(GestorMusica gestorMusica) {
        setMinSize(155, 36);
        setStyle("-fx-background-color: #37474F; -fx-text-fill: #ECEFF1; "
                + "-fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand; "
                + "-fx-border-color: #546E7A; -fx-border-width: 1; -fx-border-radius: 4; -fx-background-radius: 4;");

        gestorMusica.sincronizarBoton(this);
        setOnAction(e -> gestorMusica.alternar(this));
    }
}