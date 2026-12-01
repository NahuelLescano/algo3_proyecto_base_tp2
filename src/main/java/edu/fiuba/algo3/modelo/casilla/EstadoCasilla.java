package edu.fiuba.algo3.modelo.casilla;

import java.util.List;
import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public interface EstadoCasilla {
    void ocupar(Unidad unidad, CasillaDelTablero casilla);
    void recibirImpacto(int danio, CasillaDelTablero casilla);
    void recibirEmpuje(Unidad unidad, CasillaDelTablero casilla);
    void empujarHacia(Casilla casilla);
    void recibirEmergencia(Vek vek, CasillaDelTablero casilla);
    void agregarSiEsSueloLibreA(CasillaDelTablero casilla, List<Casilla> casillas);
    void dibujarEn(RenderizadorCasilla renderizador);
    void recibirEmergencia(Vek vek, CasillaDelTablero casilla, List<Vek> enJuego);
    void avanzarDisparoEnLinea(CasillaDelTablero casilla, Direccion direccion, Tablero tablero, Disparo disparo);
    boolean tieneMechVivo();
    Optional<Unidad> obtenerUnidad();
}
