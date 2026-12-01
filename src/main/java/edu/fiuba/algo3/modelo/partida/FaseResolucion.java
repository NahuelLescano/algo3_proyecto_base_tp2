package edu.fiuba.algo3.modelo.partida;

public class FaseResolucion implements FaseDeTurno {
    @Override
    public String obtenerNombre(){
        return "Fase Resolucion";
    }
    @Override
    public void ejecutar(Juego juego) {
        // Los ataques se ejecutan en el orden anunciado.
        // Un Vek muerto antes de su turno no ataca (lo verifica AtaqueAnunciado).
        for (AtaqueAnunciado ataque : juego.getAtaquesAnunciados()) {
            ataque.ejecutar(juego.getTablero());
        }

        juego.limpiarAtaquesAnunciados();
        juego.cambiarFase(new FaseEmergencia());
    }
}
