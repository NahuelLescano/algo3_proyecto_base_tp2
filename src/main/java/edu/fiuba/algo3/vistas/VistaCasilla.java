package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.HashMap;
import java.util.Map;

public class VistaCasilla extends StackPane implements RenderizadorCasilla {

    private static final double TAMANIO = 64;
    private static final Map<String, Image> CACHE_ICONOS = new HashMap<>();

    private final Rectangle fondo;
    private final Rectangle bordeOverlay;

    public VistaCasilla() {
        this.fondo = new Rectangle(TAMANIO, TAMANIO, Color.web("#EEEEEE"));
        this.fondo.setStroke(Color.BLACK);

        this.bordeOverlay = new Rectangle(TAMANIO - 4, TAMANIO - 4, Color.TRANSPARENT);
        this.bordeOverlay.setStrokeWidth(3);
        this.bordeOverlay.setMouseTransparent(true);

        getChildren().addAll(fondo, bordeOverlay);
    }

    public void limpiar() {
        getChildren().setAll(fondo, bordeOverlay);
        fondo.setFill(Color.web("#EEEEEE"));
        bordeOverlay.setStroke(Color.TRANSPARENT);
    }

    private void establecerTerreno(Color color, String emoji) {
        fondo.setFill(color);
        if (!emoji.isEmpty()) {
            getChildren().add(crearIcono(emoji, 34));
        }
    }

    private void establecerUnidad(String emoji, String etiquetaVida, Color colorBadge) {
        getChildren().add(crearIcono(emoji, 40));

        Label badgeVida = new Label(etiquetaVida);
        badgeVida.setStyle("-fx-background-color: " + toHex(colorBadge)
                + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 1 4; -fx-font-size: 11px;");
        StackPane.setAlignment(badgeVida, Pos.BOTTOM_RIGHT);
        getChildren().add(badgeVida);
    }

    private ImageView crearIcono(String emoji, double tamanio) {
        String codigo = Integer.toHexString(emoji.codePointAt(0));
        Image imagen = CACHE_ICONOS.computeIfAbsent(codigo, c -> {
            String url = "https://cdn.jsdelivr.net/gh/twitter/twemoji@14.0.2/assets/72x72/" + c + ".png";
            return new Image(url, 40, 40, true, true, true);
        });
        ImageView view = new ImageView(imagen);
        view.setFitWidth(tamanio);
        view.setFitHeight(tamanio);
        view.setPreserveRatio(true);
        return view;
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X",
                (int) (c.getRed() * 255), (int) (c.getGreen() * 255), (int) (c.getBlue() * 255));
    }

    // --- Terrenos ---
    @Override
    public void dibujarSuelo() {
        establecerTerreno(Color.web("#EEEEEE"), "");
    }

    @Override
    public void dibujarEdificio(int vida) {
        establecerTerreno(Color.web("#F2C14E"), "🏢");
    }

    @Override
    public void dibujarMontana() {
        establecerTerreno(Color.web("#9E9E9E"), "⛰️");
    }

    @Override
    public void dibujarAgua() {
        establecerTerreno(Color.web("#7EC8E3"), "🌊");
    }

    @Override
    public void dibujarAcido() {
        establecerTerreno(Color.web("#A8E06C"), "☢");
    }

    // --- Mechs ---
    @Override
    public void dibujarMechCombate(Mech m) {
        establecerUnidad("🤖", "M·" + m.obtenerVida(), Color.web("#1E88E5"));
    }

    @Override
    public void dibujarMechCanon(Mech m) {
        establecerUnidad("🦾", "M·" + m.obtenerVida(), Color.web("#1E88E5"));
    }

    @Override
    public void dibujarMechArtillero(Mech m) {
        establecerUnidad("🚀", "M·" + m.obtenerVida(), Color.web("#1E88E5"));
    }

    // --- Veks ---
    @Override
    public void dibujarSaltador(Vek s) {
        establecerUnidad("🕷️", "V·" + s.obtenerVida(), Color.web("#E53935"));
    }

    @Override
    public void dibujarLuciernaga(Vek l) {
        establecerUnidad("🪲", "V·" + l.obtenerVida(), Color.web("#E53935"));
    }

    @Override
    public void dibujarAvispon(Vek a) {
        establecerUnidad("🐝", "V·" + a.obtenerVida(), Color.web("#E53935"));
    }

    // --- Estados visuales adicionales (Contaminación / Selección / Alertas) ---
    public void marcarContaminada() {
        Label badgeAcido = new Label("☣");
        badgeAcido.setStyle("-fx-background-color: #689F38; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 0 3; -fx-font-size: 11px;");
        StackPane.setAlignment(badgeAcido, Pos.TOP_LEFT);
        getChildren().add(badgeAcido);
    }
    public void marcarAtaqueAnunciado(int numeroOrden) {
        Label alerta = new Label("⚔ #" + numeroOrden);
        alerta.setStyle("-fx-background-color: #D32F2F; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 1 3;");
        StackPane.setAlignment(alerta, Pos.TOP_RIGHT);
        getChildren().add(alerta);
    }

    public void marcarPuntoEmergencia() {
        Label spawn = new Label("⚠ VEK");
        spawn.setStyle("-fx-background-color: #6A1B9A; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-font-size: 10px; -fx-padding: 1 3;");
        StackPane.setAlignment(spawn, Pos.BOTTOM_LEFT);
        getChildren().add(spawn);
    }

    public void resaltar(Color colorBorde) {
        bordeOverlay.setStroke(colorBorde);
    }
}