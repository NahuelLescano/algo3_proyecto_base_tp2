package edu.fiuba.algo3.modelo.partida;

public class FaseEmergencia implements FaseDeTurno {
    @Override
    public String obtenerNombre() {
        return "Fase Emergencia";
    }

    @Override
    public void ejecutar(Juego juego) {
        for (PuntoEmergencia punto : juego.getPuntosEmergencia()) {
            punto.resolverEmergencia(juego.getTablero());
            juego.agregarVek(punto.getVek());
        }

        juego.limpiarPuntosEmergencia();
        juego.avanzarTurno();
        juego.generarPuntosEmergencia(2);
        juego.cambiarFase(new FaseVek());
    }
}