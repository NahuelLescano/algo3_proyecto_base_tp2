package edu.fiuba.algo3.modelo.arma.vek;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.arma.Disparo;
import edu.fiuba.algo3.modelo.casilla.CasillaInexistente;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.vistas.RenderizadorCasilla;

public class EscupirAcido implements AtaqueVek {
    private final Disparo disparo;

    public EscupirAcido(Disparo disparo) {
        this.disparo = disparo;
    }

    @Override
    public void atacar(Tablero tablero, Posicion origen, Posicion objetivo) {
        if (origen.equals(objetivo)) {
            throw new AtaqueInvalidoException("Ataque invalido");
        }
        Direccion direccion = origen.direccionHacia(objetivo);
        Posicion actual = origen.desplazar(direccion);

        while (actual != null) {
            actual = tablero.buscarCasilla(actual)
                    .avanzarDisparoEnLinea(actual, direccion, tablero, disparo);
        }
    }

    @Override
    public List<Posicion> posicionesAfectadas(Tablero tablero, Posicion origen, Direccion direccion) {
        List<Posicion> afectadas = new ArrayList<>();
        Posicion actual = origen.desplazar(direccion);

        while (actual != null && tablero.buscarCasilla(actual) != CasillaInexistente.INSTANCIA) {
            afectadas.add(actual);
            actual = tablero.buscarCasilla(actual).siguienteEnTrayectoria(actual, direccion);
        }
        return afectadas;
    }

    @Override
    public void dibujarVek(RenderizadorCasilla renderizador, Vek vek) {
        renderizador.dibujarLuciernaga(vek);
    }

    @Override
    public Posicion blancoDesde(Tablero tablero, Posicion origen, Direccion direccion) {
        List<Posicion> trayectoria = posicionesAfectadas(tablero, origen, direccion);
        if (trayectoria.isEmpty()) {
            return origen;
        }
        return trayectoria.get(trayectoria.size() - 1);
    }
}