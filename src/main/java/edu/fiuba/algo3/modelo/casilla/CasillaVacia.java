package edu.fiuba.algo3.modelo.casilla;

import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class CasillaVacia implements EstadoCasilla {

    public void ocupar(Unidad unidad, CasillaDelTablero casilla) {
        casilla.consultarTerreno(unidad);
    }

    public void recibirEmpuje(Unidad unidad, CasillaDelTablero casilla) {
        casilla.empujarSobreTerreno(unidad);
    }

    public void empujarHacia(Casilla destino) {

    }

    public void recibirImpacto(int destino, CasillaDelTablero casilla) {
        casilla.impactarTerreno(destino);
    }

    public void recibirEmergencia(Vek vek, CasillaDelTablero casilla) {
        casilla.ocupar(vek);
    }

    @Override
    public Optional<Unidad> obtenerUnidad() {
        return Optional.empty();
    }

    @Override
    public void avanzarDisparoEnLinea(CasillaDelTablero casilla, Direccion direccion, Tablero tablero,
            Disparo disparo) {
        casilla.avanzarDisparoSobreTerreno(direccion, tablero, disparo);
    }

    @Override
    public boolean tieneMechVivo() {
        return false;
    }
}
