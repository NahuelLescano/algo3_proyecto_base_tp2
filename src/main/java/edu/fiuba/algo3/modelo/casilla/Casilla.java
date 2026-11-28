package edu.fiuba.algo3.modelo.casilla;

import java.util.Optional;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.Terreno;
import edu.fiuba.algo3.modelo.unidad.Unidad;

// TODO: me parece que la interfaz es gigante y existen clases no sobreescriben todos los métodos
// Se podría separar en dos interfaces
public interface Casilla extends Destino {
    // TODO: sacar los getters
    Terreno getTerreno();
    Posicion getPosicion();
    Optional<Unidad> getUnidad();

    void ocupar(Unidad unidad);
    void recibirEmpuje(Unidad empujada);
    void empujarHacia(Casilla destino);
    void recibirImpacto(int danio);
    void desocupar();
    Posicion avanzarDisparoEnLinea(Posicion actual, Direccion direccion, Tablero tablero, Disparo disparo);
    boolean estaOcupada();
    boolean bloqueaElPaso();
    boolean esHostilParaTerrestre();
}
