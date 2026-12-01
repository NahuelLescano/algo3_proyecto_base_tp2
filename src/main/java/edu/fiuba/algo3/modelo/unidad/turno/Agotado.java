package edu.fiuba.algo3.modelo.unidad.turno;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.excepciones.MovimientoInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;

import java.util.Collections;
import java.util.List;

public class Agotado implements EstadoTurnoMech {

    @Override
    public void mover(Mech mech, Casilla destino, Tablero tablero, ControladorDeshacer controlador) {
        throw new MovimientoInvalidoException("El Mech ya completó sus acciones en este turno.");
    }

    @Override
    public void atacar(Mech mech, Casilla objetivo, Tablero tablero, ControladorDeshacer controlador) {
        throw new AtaqueInvalidoException("El Mech ya atacó en este turno.");
    }

    @Override
    public void deshacerMovimiento(Mech mech, Tablero tablero) {
        throw new AccionInvalidaException("No se puede deshacer el movimiento después de haber atacado.");
    }
    @Override
    public List<Casilla> obtenerCasillasAlcanzables(Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }

    @Override
    public List<Casilla> obtenerObjetivosValidos(Mech mech, Tablero tablero) {
        return Collections.emptyList();
    }

}
