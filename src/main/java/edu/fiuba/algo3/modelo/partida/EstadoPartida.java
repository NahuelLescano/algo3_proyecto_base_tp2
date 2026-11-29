package edu.fiuba.algo3.modelo.partida;

public interface EstadoPartida {

    void finalizarFaseJugador(Juego juego);

    void ejecutar(FaseDeTurno fase,  Juego juego);
    
    EstadoPartida cambiarA(EstadoPartida nuevo);
}
