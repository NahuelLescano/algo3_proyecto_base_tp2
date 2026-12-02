package edu.fiuba.algo3.modelo.unidad.ia;


import java.util.List;
import edu.fiuba.algo3.modelo.tablero.*;

public class ObjetivoEdificio implements Objetivo {
    @Override
    public List<Posicion> posicionesEn(Tablero tablero) {
        return tablero.posicionesDeEdificios();
    }
}
