package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

public class Terrestre implements Desplazamiento {

    private final boolean evitaTerrenosHostiles;

    public Terrestre() {
        this(false);
    }

    public Terrestre(boolean evitaTerrenosHostiles) {
        this.evitaTerrenosHostiles = evitaTerrenosHostiles;
    }

    @Override
    public void afectar(Efecto efecto, Unidad unidad) {
        efecto.afectarTerrestre(unidad);
    }

    @Override
    public boolean puedeAtravesar(Casilla casilla) {
        if (casilla.estaOcupada() || casilla.bloqueaElPaso()) {
            return false;
        }
        return !evitaTerrenosHostiles || !casilla.esHostilParaTerrestre();
    }

    @Override
    public boolean puedeTerminarEn(Casilla casilla) {
        return puedeAtravesar(casilla);
    }

    @Override
    public boolean puedeTerminarSeguramenteEn(Casilla casilla) {
        return !casilla.esHostilParaTerrestre();
    }
}
