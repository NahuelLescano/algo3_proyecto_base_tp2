package edu.fiuba.algo3.modelo.unidad;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.terreno.efecto.Efecto;

import java.util.List;

public interface Desplazamiento {
    public void afectar(Efecto efecto, Unidad unidad);
    List<Casilla> casillasAlcanzables(Tablero tablero, Posicion origen, int rango);
    List<Posicion> destinosPara(Tablero tablero, Posicion origen, int rango);

}
