package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.SystemInfo;
import edu.fiuba.algo3.modelo.estructura.RedElectrica;
import edu.fiuba.algo3.modelo.partida.ContadorDeTurnos;
import edu.fiuba.algo3.modelo.partida.Juego;
import edu.fiuba.algo3.modelo.partida.juego.CondicionDeFin;
import edu.fiuba.algo3.modelo.partida.juego.MechsDestruidos;
import edu.fiuba.algo3.modelo.partida.juego.RedElectricaAgotada;
import edu.fiuba.algo3.modelo.partida.juego.TurnosCompletados;
import edu.fiuba.algo3.modelo.tablero.GeneradorDeMapa;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;


import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * JavaFX App
 */
public class App extends Application {

    private static final int TURNOS_TOTALES = 5;

    @Override
    public void start(Stage stage) {
        Random random = new Random();
        String[] mapa = new GeneradorDeMapa(random).generar();

        Tablero tablero = new Tablero(mapa, new ParserTablero());
        RedElectrica redElectrica = new RedElectrica();

        MechFactory fabrica = new MechFactory();
        List<Mech> mechs = Arrays.asList(
                fabrica.crearMechDeCombate(),
                fabrica.crearMechCanon(),
                fabrica.crearMechArtillero());

        ContadorDeTurnos turnos = new ContadorDeTurnos(TURNOS_TOTALES);
        List<CondicionDeFin> condiciones = Arrays.asList(
                new RedElectricaAgotada(redElectrica),
                new MechsDestruidos(mechs),
                new TurnosCompletados(turnos));

        Juego juego = new Juego(tablero, redElectrica, mechs, condiciones, turnos, random);

        BorderPane raiz = new BorderPane();

        PanelRedElectrica panelRed = new PanelRedElectrica();
        panelRed.actualizar(juego.getRedElectrica());

        raiz.setTop(panelRed);
        raiz.setCenter(new VistaTablero(mapa));

        stage.setTitle("Into the Breach");
        stage.setScene(new Scene(raiz, 700, 700));
        stage.show();
    }
}