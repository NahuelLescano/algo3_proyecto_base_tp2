package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class IAVek {

    private List<ReglaDeComportamiento> reglas;

    public IAVek() {
        this.reglas = List.of(
                new ReglaAtacarEdificio(),
                new ReglaAtacarMech(),
                new ReglaAcercarseEdificio());
    }

    public DecisionVek decidir(Vek vek, Tablero tablero) {
        for (ReglaDeComportamiento regla : reglas) {
            DecisionVek decision = regla.ejecutar(vek, tablero);
            if (decision != null) {
                return decision;
            }
        }
        return DecisionVek.sinAtaque(vek.posicion());
    }

    static public List<Posicion> candidatas(Vek vek, Tablero tablero) {
        List<Posicion> candidatas = new ArrayList<>(vek.casillasAlcanzables(tablero));
        candidatas.add(vek.posicion());
        candidatas.sort(Comparator.comparingInt(Posicion::getFila)
                .thenComparingInt(Posicion::getColumna));
        return candidatas;
    }
}
