package edu.fiuba.algo3.modelo.unidad.ia;

import java.util.List;
import edu.fiuba.algo3.modelo.tablero.*;

public interface Objetivo {
    List<Posicion> posicionesEn(Tablero tablero);
}
