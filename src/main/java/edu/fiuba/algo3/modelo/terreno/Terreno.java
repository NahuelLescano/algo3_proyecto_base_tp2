package edu.fiuba.algo3.modelo.terreno;

import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.casilla.Destino;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface Terreno {
    void recibir(Unidad unidad, Destino casilla);
    Terreno recibirImpacto(int danio);
    Terreno recibirEmpuje(Unidad empujada, Destino destino);
    char obtenerSimbolo();

    boolean bloqueaMovimiento();
    boolean esHostilParaTerrestre();
    void registrarObservador(ObservadorEdificio observador);
    void avanzarDisparoEnLinea(Casilla actual, Direccion direccion, Tablero tablero, Disparo disparo);
    boolean esEdificio();

    default void agregarSiEsSueloLibre(Casilla casilla, List<Casilla> casillas) {}
    void dibujarEn(RenderizadorCasilla renderizador);
}
