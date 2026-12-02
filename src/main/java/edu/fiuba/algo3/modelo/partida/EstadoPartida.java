package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;

import java.util.Collections;
import java.util.List;

public interface EstadoPartida {

    void finalizarFaseJugador(Juego juego);

    void ejecutar(FaseDeTurno fase,  Juego juego);
    
    EstadoPartida cambiarA(EstadoPartida nuevo);

    default void moverMech(FaseDeTurno fase, Mech mech, Posicion destino,
                           Tablero tablero, ControladorDeshacer controlador) {
        throw new AccionInvalidaException("La partida ya finalizó.");
    }

    default void atacarConMech(FaseDeTurno fase, Mech mech, Posicion objetivo,
                               Tablero tablero, ControladorDeshacer controlador) {
        throw new AccionInvalidaException("La partida ya finalizó.");
    }

    default void deshacerMovimiento(FaseDeTurno fase, Tablero tablero,
                                    ControladorDeshacer controlador) {
        throw new AccionInvalidaException("La partida ya finalizó.");
    }
    default List<Casilla> obtenerCasillasAlcanzables(FaseDeTurno fase, Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }

    default List<Casilla> obtenerObjetivosValidos(FaseDeTurno fase, Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }
    default void notificarSiFinalizo(ManejadorFinDePartida manejador) {

    }

}
