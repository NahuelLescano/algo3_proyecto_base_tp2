package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.vistas.paneles.PanelAcciones;
import edu.fiuba.algo3.vistas.paneles.PanelGlosario;
import edu.fiuba.algo3.vistas.paneles.PanelInfo;
import edu.fiuba.algo3.vistas.paneles.PanelRedElectrica;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class VistaPartida extends StackPane {

    private PanelRedElectrica panelRedElectrica;
    private PanelInfo panelInfo;
    private VistaTablero vistaTablero;
    private PanelAcciones panelAcciones;

    public VistaPartida(PanelRedElectrica panelRedElectrica, PanelInfo panelInfo,
                        VistaTablero vistaTablero, PanelAcciones panelAcciones) {
        this.panelRedElectrica = panelRedElectrica;
        this.panelInfo = panelInfo;
        this.vistaTablero = vistaTablero;
        this.panelAcciones = panelAcciones;

        BorderPane layoutPrincipal = new BorderPane();

        VBox cabecera = new VBox(panelRedElectrica, panelInfo);
        layoutPrincipal.setTop(cabecera);

        vistaTablero.setAlignment(Pos.CENTER);
        layoutPrincipal.setCenter(vistaTablero);

        layoutPrincipal.setBottom(panelAcciones);
        layoutPrincipal.setRight(new PanelGlosario());
        layoutPrincipal.setStyle("-fx-background-color: #1C2529;");

        getChildren().add(layoutPrincipal);
    }

    public void mostrarFinDePartida(VistaFinDePartida vistaFin) {
        StackPane capaOscura = new StackPane(vistaFin);
        capaOscura.setStyle("-fx-background-color: rgba(0, 0, 0, 0.72);");
        capaOscura.setAlignment(Pos.CENTER);
        getChildren().add(capaOscura);
    }

    public PanelRedElectrica getPanelRedElectrica() {
        return panelRedElectrica;
    }

    public PanelInfo getPanelInfo() {
        return panelInfo;
    }

    public VistaTablero getVistaTablero() {
        return vistaTablero;
    }

    public PanelAcciones getPanelAcciones() {
        return panelAcciones;
    }
}