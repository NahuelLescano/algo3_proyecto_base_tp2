package edu.fiuba.algo3.vistas;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class VistaPartida extends BorderPane {

    private final PanelRedElectrica panelRedElectrica;
    private final PanelInfo panelInfo;
    private final VistaTablero vistaTablero;
    private final PanelAcciones panelAcciones;

    public VistaPartida(PanelRedElectrica panelRedElectrica, PanelInfo panelInfo,
                        VistaTablero vistaTablero, PanelAcciones panelAcciones) {
        this.panelRedElectrica = panelRedElectrica;
        this.panelInfo = panelInfo;
        this.vistaTablero = vistaTablero;
        this.panelAcciones = panelAcciones;

        VBox cabecera = new VBox(panelRedElectrica, panelInfo);
        setTop(cabecera);

        vistaTablero.setAlignment(Pos.CENTER);
        setCenter(vistaTablero);

        setBottom(panelAcciones);
        setStyle("-fx-background-color: #1C2529;");
        setRight(new PanelGlosario());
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