package edu.fiuba.algo3.vistas;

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
import edu.fiuba.algo3.modelo.unidad.ia.ObjetivoEdificio;
import edu.fiuba.algo3.modelo.unidad.ia.ObjetivoMech;
import edu.fiuba.algo3.modelo.unidad.ia.ReglaAcercarse;
import edu.fiuba.algo3.modelo.unidad.ia.ReglaAtacar;
import edu.fiuba.algo3.vistas.estado.ControladorPartida;
import edu.fiuba.algo3.modelo.unidad.ia.*;
import edu.fiuba.algo3.vistas.paneles.PanelAcciones;
import edu.fiuba.algo3.vistas.paneles.PanelInfo;
import edu.fiuba.algo3.vistas.paneles.PanelRedElectrica;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class App extends Application {

    private static final int TURNOS_TOTALES = 5;
    private final GestorMusica gestorMusica = new GestorMusica();


    @Override
    public void start(Stage stage) {
        stage.setTitle("Into the Breach");
        mostrarMenuPrincipal(stage);
        stage.show();
    }

    private void mostrarMenuPrincipal(Stage stage) {
        VistaMenuPrincipal menu = new VistaMenuPrincipal(gestorMusica, () -> iniciarNuevaPartida(stage));
        stage.setScene(new Scene(menu, 1020, 760));
    }

    private void iniciarNuevaPartida(Stage stage) {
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

        ReglaDeComportamiento ia = new ReglaAtacar(new ObjetivoEdificio(), new ReglaAtacar(new ObjetivoMech(), new ReglaAcercarse()));

        Juego juego = new Juego(tablero, redElectrica, mechs, condiciones, turnos, ia, random);
        juego.generarVeksIniciales(3);
        juego.generarPuntosEmergencia(1);

        VistaPartida vistaPartida = new VistaPartida(
                new PanelRedElectrica(),
                new PanelInfo(),
                new VistaTablero(juego),
                new PanelAcciones(gestorMusica)
        );

        ControladorPartida controlador = new ControladorPartida(
                juego,
                vistaPartida,
                () -> iniciarNuevaPartida(stage)
        );
        controlador.iniciar();

        stage.setScene(new Scene(vistaPartida, 1020, 760));
    }
}