package edu.fiuba.algo3.modelo.casilla;

import java.util.List;
import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.excepciones.CasillaOcupadaException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Unidad;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class CasillaOcupada implements EstadoCasilla {

    private Unidad unidad;

    public CasillaOcupada(Unidad unidad) {
        this.unidad = unidad;
    }

    @Override
    public void ocupar(Unidad unidad, CasillaDelTablero casilla) {
        throw new CasillaOcupadaException("La casilla ya está ocupada.");
    }

    @Override
    public void recibirImpacto(int danio, CasillaDelTablero casilla) {
        unidad.recibirDanio(danio);
    }

    @Override
    public void recibirEmpuje(Unidad empujada, CasillaDelTablero casilla) {
        empujada.recibirDanio(1);
        unidad.recibirDanio(1);
    }

    @Override
    public void empujarHacia(Casilla destino) {
        destino.recibirEmpuje(unidad);
    }

    @Override
    public Optional<Unidad> obtenerUnidad() {
        return Optional.of(unidad);
    }

    @Override
    public void dibujarEn(RenderizadorCasilla renderizador) {
        unidad.dibujarEn(renderizador);
    }

    @Override
    public void avanzarDisparoEnLinea(CasillaDelTablero casilla, Direccion direccion, Tablero tablero,
            Disparo disparo) {
        disparo.impactarA(this.unidad);
        disparo.resolverPostImpacto(casilla, direccion, tablero);
    }

    @Override
    public boolean tieneMechVivo() {
        return this.unidad.esMech() && this.unidad.estaVivo();
    }

    @Override
    public void agregarSiEsSueloLibreA(CasillaDelTablero casilla, List<Casilla> casillas) {
    }

    @Override
    public void recibirEmergencia(Vek vek, CasillaDelTablero casilla, List<Vek> enJuego) {
        unidad.recibirDanio(1);
    }
}
