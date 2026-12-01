package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;

import java.util.List;

public class EnCurso implements EstadoPartida {

    @Override
    public void ejecutar(FaseDeTurno fase, Juego juego) {
        fase.ejecutar(juego);
    }

    @Override
    public void finalizarFaseJugador(Juego juego) {
        juego.cambiarFase(new FaseResolucion());
        juego.ejecutarFaseActual();
    }

    @Override
    public EstadoPartida cambiarA(EstadoPartida nuevo) {
        return nuevo;
    }

    @Override
    public void moverMech(FaseDeTurno fase, Mech mech, Posicion destino,
                          Tablero tablero, ControladorDeshacer controlador) {
        fase.moverMech(mech, destino, tablero, controlador);
    }

    @Override
    public void atacarConMech(FaseDeTurno fase, Mech mech, Posicion objetivo,
                              Tablero tablero, ControladorDeshacer controlador) {
        fase.atacarConMech(mech, objetivo, tablero, controlador);
    }

    @Override
    public void deshacerMovimiento(FaseDeTurno fase, Tablero tablero,
                                   ControladorDeshacer controlador) {
        fase.deshacerMovimiento(tablero, controlador);
    }
    @Override
    public List<Casilla> obtenerCasillasAlcanzables(FaseDeTurno fase, Mech mech, Tablero tablero) {
        return fase.obtenerCasillasAlcanzables(mech, tablero);
    }

    @Override
    public List<Casilla> obtenerObjetivosValidos(FaseDeTurno fase, Mech mech, Tablero tablero) {
        return fase.obtenerObjetivosValidos(mech, tablero);
    }
}