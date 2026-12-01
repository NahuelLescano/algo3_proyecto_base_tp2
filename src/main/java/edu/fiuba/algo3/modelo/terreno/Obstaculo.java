package edu.fiuba.algo3.modelo.terreno;

import edu.fiuba.algo3.modelo.casilla.Destino;
import edu.fiuba.algo3.modelo.estructura.ObservadorEdificio;
import edu.fiuba.algo3.modelo.excepciones.CasillaOcupadaException;
import edu.fiuba.algo3.modelo.unidad.Unidad;

public abstract class Obstaculo implements Terreno {
    @Override
    public void recibir(Unidad unidad, Destino casilla) {
        throw new CasillaOcupadaException("Casilla ocupada por terreno no transitable");
    }

    @Override
    public boolean bloqueaMovimiento() {
        return true;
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

    @Override
    public Terreno recibirEmpuje(Unidad empujada, Destino destino) {
        empujada.recibirDanio(1);
        return this.recibirImpacto(1);
    }
}
