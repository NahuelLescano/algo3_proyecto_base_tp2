package edu.fiuba.algo3.modelo.casilla;

import java.util.List;
import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class CasillaVacia implements EstadoCasilla {

    @Override
    public void ocupar(Unidad unidad, CasillaDelTablero casilla) {
        casilla.consultarTerreno(unidad);
    }

    @Override
    public void recibirEmpuje(Unidad unidad, CasillaDelTablero casilla) {
        casilla.empujarSobreTerreno(unidad);
    }

    @Override
    public void empujarHacia(Casilla destino) {
    }

    @Override
    public void recibirImpacto(int destino, CasillaDelTablero casilla) {
        casilla.impactarTerreno(destino);
    }

    @Override
    public void recibirEmergencia(Vek vek, CasillaDelTablero casilla, List<Vek> enJuego) {
        casilla.ocupar(vek);
        enJuego.add(vek);
    }

    @Override
    public void agregarSiEsSueloLibreA(CasillaDelTablero casilla, List<Casilla> casillas) {
        casilla.agregarSiTerrenoEsSueloLibreA(casillas);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        // No hay unidad para dibujar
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
