package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;

import java.util.Collections;
import java.util.List;

public interface FaseDeTurno {
    public String obtenerNombre();

    public void ejecutar(Juego juego);

    default void finalizarFaseJugador(Juego juego) {
        throw new AccionInvalidaException("No se puede finalizar el turno fuera de la Fase del Jugador.");
    }

    default void moverMech(Mech mech, Posicion destino, Tablero tablero, ControladorDeshacer controlador) {
        throw new AccionInvalidaException("Solo se puede mover un Mech durante la Fase del Jugador.");
    }

    default void atacarConMech(Mech mech, Posicion objetivo, Tablero tablero, ControladorDeshacer controlador) {
        throw new AccionInvalidaException("Solo se puede atacar con un Mech durante la Fase del Jugador.");
    }

    default void deshacerMovimiento(Tablero tablero, ControladorDeshacer controlador) {
        throw new AccionInvalidaException("Solo se puede deshacer un movimiento durante la Fase del Jugador.");
    }

    default List<Casilla> obtenerCasillasAlcanzables(Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }

    default List<Casilla> obtenerObjetivosValidos(Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }
}
