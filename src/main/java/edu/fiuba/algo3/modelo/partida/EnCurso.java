package edu.fiuba.algo3.modelo.partida;

public class EnCurso implements EstadoPartida {

    @Override
    public void ejecutar(FaseDeTurno fase, Juego juego) {
        fase.ejecutar(juego);
    }

    @Override
    public void finalizarFaseJugador(Juego juego) {
        juego.cambiarFase(new FaseResolucion());
        juego.ejecutarFaseActual();
    }

    @Override
    public EstadoPartida cambiarA(EstadoPartida nuevo) {
        return nuevo;
    }
}