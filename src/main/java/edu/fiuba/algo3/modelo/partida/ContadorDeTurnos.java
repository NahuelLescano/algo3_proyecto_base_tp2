package edu.fiuba.algo3.modelo.partida;

import java.util.ArrayList;
import java.util.List;

import edu.fiuba.algo3.modelo.unidad.avisos.Avisos;

public class ContadorDeTurnos {
    private int total;
    private int actual = 1;
    private List<Avisos> avisos = new ArrayList<>();

    public ContadorDeTurnos(int total) { this.total = total; }

    public void agregarAviso(Avisos aviso) {
        avisos.add(aviso);
    }

    public void avanzar() {            
        actual++;
        if (actual > total) {
            avisos.forEach(Avisos::avisar);
            avisos.clear();
        }
    }

    public int getActual() { return actual; }
    public int getTotal() { return total; }
}
