package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

public class Volador implements Desplazamiento {

    @Override
    public void afectar(Efecto efecto, Unidad unidad) {
        efecto.afectarVolador(unidad);
    }

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        return true;
    }

    @Override
    public boolean puedeTerminarEn(Casilla casilla) {
        return !casilla.bloqueaElPaso() && !casilla.estaOcupada();
    }

    @Override
    public boolean puedeTerminarSeguramenteEn(Casilla casilla) {
        return true;
    }
}
