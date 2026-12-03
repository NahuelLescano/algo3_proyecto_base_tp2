package edu.fiuba.algo3.vistas.paneles;

import edu.fiuba.algo3.vistas.BotonMusica;
import edu.fiuba.algo3.vistas.GestorMusica;
import edu.fiuba.algo3.vistas.estado.ControladorPartida;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.geometry.Orientation;


public class PanelAcciones extends HBox {

    private final HBox contenedorAccionesMech;
    private final Button botonMover;
    private final Button botonAtacar;
    private final Button botonDeshacer;
    private final Button botonFinalizarTurno;
    private final Button botonSalir;

    public PanelAcciones(GestorMusica gestorMusica) {
        setSpacing(14);
        setPadding(new Insets(12));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #263238;");

        this.botonMover = crearBoton("Mover", "#2E7D32");
        this.botonAtacar = crearBoton("Atacar", "#EF6C00");

        Separator separador = new Separator(Orientation.VERTICAL);
        this.contenedorAccionesMech = new HBox(10, botonMover, botonAtacar, separador);
        this.contenedorAccionesMech.setAlignment(Pos.CENTER);
        ocultarAccionesDeMech();

        this.botonDeshacer = crearBoton("Deshacer Movimiento", "#455A64");
        this.botonFinalizarTurno = crearBoton("Finalizar Turno", "#1565C0");
        this.botonSalir = crearBoton("Salir", "#B71C1C");

        this.botonSalir.setOnAction(e -> Platform.exit());
        BotonMusica botonMusica = new BotonMusica(gestorMusica);

        getChildren().addAll(contenedorAccionesMech, botonDeshacer, botonFinalizarTurno, botonMusica, botonSalir);


    }

    private Button crearBoton(String texto, String colorFondo) {
        Button boton = new Button(texto);
        boton.setMinSize(115, 36);
        boton.setStyle(estiloBase(colorFondo));
        return boton;
    }

    private String estiloBase(String colorFondo) {
        return "-fx-background-color: " + colorFondo
                + "; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;";
    }

    private String estiloActivo(String colorFondo) {
        return estiloBase(colorFondo)
                + " -fx-border-color: #FFFFFF; -fx-border-width: 2; -fx-border-radius: 3;";
    }

    public void conectarControlador(ControladorPartida controlador) {
        botonMover.setOnAction(e -> controlador.alPresionarMover());
        botonAtacar.setOnAction(e -> controlador.alPresionarAtacar());
        botonDeshacer.setOnAction(e -> controlador.alPresionarDeshacer());
        botonFinalizarTurno.setOnAction(e -> controlador.alPresionarFinalizarTurno());
    }

    public void mostrarAccionesDeMech() {
        contenedorAccionesMech.setVisible(true);
        contenedorAccionesMech.setManaged(true);
        botonMover.setStyle(estiloBase("#2E7D32"));
        botonAtacar.setStyle(estiloBase("#EF6C00"));
    }

    public void mostrarModoMoverActivo() {
        contenedorAccionesMech.setVisible(true);
        contenedorAccionesMech.setManaged(true);
        botonMover.setStyle(estiloActivo("#43A047"));
        botonAtacar.setStyle(estiloBase("#EF6C00"));
    }

    public void mostrarModoAtacarActivo() {
        contenedorAccionesMech.setVisible(true);
        contenedorAccionesMech.setManaged(true);
        botonMover.setStyle(estiloBase("#2E7D32"));
        botonAtacar.setStyle(estiloActivo("#FB8C00"));
    }

    public void ocultarAccionesDeMech() {
        contenedorAccionesMech.setVisible(false);
        contenedorAccionesMech.setManaged(false);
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
        ocultarAccionesDeMech();
    }

}