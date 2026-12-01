package edu.fiuba.algo3.entrega_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.fiuba.algo3.modelo.casilla.Casilla;
import edu.fiuba.algo3.modelo.tablero.Direccion;
import edu.fiuba.algo3.modelo.tablero.ParserTablero;
import edu.fiuba.algo3.modelo.tablero.Posicion;
import edu.fiuba.algo3.modelo.tablero.Tablero;
import edu.fiuba.algo3.modelo.unidad.Mech;
import edu.fiuba.algo3.modelo.unidad.MechFactory;
import edu.fiuba.algo3.modelo.unidad.Vek;
import edu.fiuba.algo3.modelo.unidad.VekFactory;

public class AtaqueVekTest {

    private static final String[] MAPA_VACIO = {
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------",
            "--------"
    };

    private MechFactory mechFactory;
    private VekFactory vekFactory;
    private Tablero tablero;

    @BeforeEach
    public void setup() {
        this.mechFactory = new MechFactory();
        this.vekFactory = new VekFactory();
        this.tablero = new Tablero(MAPA_VACIO, new ParserTablero());
    }

    @Test
    public void laLuciernagaDisparaHaciaElSur() {
        Vek luciernaga = vekFactory.crearLuciernaga();
        Mech mech = mechFactory.crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(1, 2));
        tablero.colocarUnidad(mech, new Posicion(3, 2));

        luciernaga.ejecutarAtaque(tablero, Direccion.SUR);

        assertEquals(2, mech.getVidaActual());
    }

    @Test
    public void laLuciernagaDisparaHaciaElNorte() {
        Vek luciernaga = vekFactory.crearLuciernaga();
        Mech mech = mechFactory.crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(3, 2));
        tablero.colocarUnidad(mech, new Posicion(1, 2));

        luciernaga.ejecutarAtaque(tablero, Direccion.NORTE);

        assertEquals(2, mech.getVidaActual());
    }

    @Test
    public void laLuciernagaSoloPuedeAtacarAlPrimerObjetivoDeLaLinea() {
        Vek luciernaga = vekFactory.crearLuciernaga();
        Mech mech = mechFactory.crearMechDeCombate();
        tablero.colocarUnidad(luciernaga, new Posicion(1, 2));
        tablero.colocarUnidad(mech, new Posicion(3, 2));

        Casilla origen = tablero.buscarCasilla(new Posicion(1, 2));
        Casilla primerObjetivo = tablero.buscarCasilla(new Posicion(3, 2));
        Casilla detrasDelObjetivo = tablero.buscarCasilla(new Posicion(4, 2));

        assertTrue(luciernaga.puedeAtacarA(origen, primerObjetivo, tablero));
        assertFalse(luciernaga.puedeAtacarA(origen, detrasDelObjetivo, tablero));
    }
}
