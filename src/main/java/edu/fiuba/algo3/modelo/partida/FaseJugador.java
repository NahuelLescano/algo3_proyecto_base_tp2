package edu.fiuba.algo3.modelo.partida;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.turno.ControladorDeshacer;

import java.util.List;

public class FaseJugador implements FaseDeTurno {

        @Override
        public String obtenerNombre() {
        return "Fase del Jugador";
    }

        @Override
        public void ejecutar(Juego juego) {
        juego.reiniciarTurnosDeMechs();
        juego.getControladorDeshacer().reiniciarTurno();
    }

        @Override
        public void moverMech(Mech mech, Posicion destino, Tablero tablero, ControladorDeshacer controlador) {
        mech.mover(destino, tablero, controlador);
    }

        @Override
        public void atacarConMech(Mech mech, Posicion objetivo, Tablero tablero, ControladorDeshacer controlador) {
        mech.atacar(objetivo, tablero, controlador);
    }

        @Override
        public void deshacerMovimiento(Tablero tablero, ControladorDeshacer controlador) {
        controlador.deshacerUltimoMovimiento(tablero);
    }

        @Override
        public void finalizarFaseJugador(Juego juego) {
        juego.cambiarFase(new FaseResolucion());
    }

        @Override
        public List<Casilla> obtenerCasillasAlcanzables(Mech mech, Tablero tablero) {
        return mech.obtenerCasillasAlcanzables(tablero);
        }

        @Override
        public List<Casilla> obtenerObjetivosValidos(Mech mech, Tablero tablero) {
            return mech.obtenerObjetivosValidos(tablero);
        }
}
