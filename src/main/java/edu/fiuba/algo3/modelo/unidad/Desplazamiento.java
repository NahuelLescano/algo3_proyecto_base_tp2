package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

public interface Desplazamiento {
    void afectar(Efecto efecto, Unidad unidad);
    boolean puedeAtravesar(Casilla casilla);
    boolean puedeTerminarEn(Casilla casilla);
    boolean puedeTerminarSeguramenteEn(Casilla casilla);
}
