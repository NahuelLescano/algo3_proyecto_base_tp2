package edu.fiuba.algo3.vistas;

import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class VistaCasilla extends StackPane {

    private static final double TAMANIO = 64;

    public VistaCasilla(String emoji, Color fondo) {
        Rectangle rectangulo = new Rectangle(TAMANIO, TAMANIO, fondo);
        rectangulo.setStroke(Color.BLACK);
        getChildren().add(rectangulo);


        if (!emoji.isEmpty()) {
            String codigo = Integer.toHexString(emoji.codePointAt(0));
            String url = "https://cdn.jsdelivr.net/gh/twitter/twemoji@14.0.2/assets/72x72/" + codigo + ".png";
            ImageView icono = new ImageView(new Image(url, 36, 36, true, true, true));
            getChildren().add(icono);
        }


    }
}
