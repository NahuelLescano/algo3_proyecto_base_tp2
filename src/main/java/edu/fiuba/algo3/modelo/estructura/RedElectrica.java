package edu.fiuba.algo3.modelo.estructura;
import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.unidad.avisos.*;
public class RedElectrica implements Daniable, ObservadorEdificio {
    private int vida = 5;
    private List<Avisos> avisos = new ArrayList<>();

    public int getEnergia() {
        return vida;
    }

    @Override
    public void recibirDanio(int danio) {
        this.vida -= danio;
        if (vida <= 0){
            avisos.forEach(Avisos :: avisar);
        }
    }

    @Override
    public void enEdificioDestruido() {
        this.recibirDanio(1);
    }

    public void registrarEdificioDestruido() {
        this.recibirDanio(1);
    }

    public void agregarAviso(Avisos aviso){
        avisos.add(aviso);
    }

}
