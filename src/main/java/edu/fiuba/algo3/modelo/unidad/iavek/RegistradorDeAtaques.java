package edu.fiuba.algo3.modelo.unidad.iavek;

import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.unidad.Vek;

public interface RegistradorDeAtaques {
    void registrarAtaque(Vek vek, Direccion direccion);
}
