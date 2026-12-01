package edu.fiuba.algo3.modelo.unidad.turno;

import java.util.List;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;

public interface EstadoTurnoMech {
    void mover(Mech mech, Casilla destino, Tablero tablero, ControladorDeshacer controlador);
    void atacar(Mech mech, Casilla objetivo, Tablero tablero, ControladorDeshacer controlador);
    void deshacerMovimiento(Mech mech, Tablero tablero);

    List<Casilla> obtenerCasillasAlcanzables(Mech mech, Tablero tablero);
    List<Casilla> obtenerObjetivosValidos(Mech mech, Tablero tablero);
}