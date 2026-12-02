package edu.fiuba.algo3.modelo.partida;

public class Derrota implements EstadoPartida {

    @Override
    public void ejecutar(FaseDeTurno fase, Juego juego) {
        // La partida ya terminó
    }

    @Override
    public void finalizarFaseJugador(Juego juego) {
        // La partida ya terminó
    }

    @Override
    public EstadoPartida cambiarA(EstadoPartida nuevo) {
        return this;
        // el primer final es el definitivo
    }
    @Override
    public void notificarSiFinalizo(ManejadorFinDePartida manejador) {
        manejador.alPerder();
    }
}