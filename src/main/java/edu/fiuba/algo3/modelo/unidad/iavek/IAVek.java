package edu.fiuba.algo3.modelo.unidad.iavek;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Vek;

public class IAVek {
    private List<ReglaDeComportamiento> reglas;

    public IAVek() {
        this(List.of(
                new ReglaAtacarEdificio(),
                new ReglaAtacarMech(),
                new ReglaAcercarseEdificio()));
    }

    public IAVek(List<ReglaDeComportamiento> reglas) {
        this.reglas = reglas;
    }

    public DecisionVek decidir(Vek vek, Tablero tablero) {
        for (ReglaDeComportamiento regla : reglas) {
            Optional<DecisionVek> decision = regla.ejecutar(vek, tablero);
            if (decision.isPresent()) {
                return decision.get();
            }
        }
        return new DecisionSinAccion();
    }

    public static List<Posicion> candidatas(Vek vek, Tablero tablero) {
        List<Posicion> candidatas = new ArrayList<>();
        candidatas.add(vek.posicionEn(tablero));

        for (Posicion pos : vek.casillasAlcanzables(tablero)) {
            Casilla casilla = tablero.buscarCasilla(pos);
            if (vek.puedeTerminarSeguramenteEn(casilla)) {
                candidatas.add(pos);
            }
        }

        candidatas.sort(null);
        return candidatas;
    }
}
