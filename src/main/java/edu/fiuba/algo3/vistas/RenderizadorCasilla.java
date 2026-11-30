package edu.fiuba.algo3.vistas;


import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.Vek;


public interface RenderizadorCasilla {
    // Terrenos
    void dibujarSuelo();
    void dibujarEdificio(int vida);
    void dibujarMontana();
    void dibujarAgua();
    void dibujarAcido();

    // Mechs
    void dibujarMechCombate(Mech mech);
    void dibujarMechCanon(Mech mech);
    void dibujarMechArtillero(Mech mech);

    // Veks
    void dibujarSaltador(Vek vek);
    void dibujarLuciernaga(Vek vek);
    void dibujarAvispon(Vek vek);
}