package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.casilla.Destino;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public abstract class TerrenoTransitable implements Terreno {
    @Override
    public Terreno recibirImpacto(int danio) {
        return this;
    }

    @Override
    public Terreno recibirEmpuje(Unidad empujada, Destino destino) {
        this.recibir(empujada, destino);
        return this;
    }

    @Override
    public boolean bloqueaMovimiento() {
        return false;
    }

    @Override
    public boolean esHostilParaTerrestre() {
        return false;
    }

    @Override
    public void registrarObservador(ObservadorEdificio observador) {
    }

    @Override
    public boolean esEdificio() {
        return false;
    }
}
