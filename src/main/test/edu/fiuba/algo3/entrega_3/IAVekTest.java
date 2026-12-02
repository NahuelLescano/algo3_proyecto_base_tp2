package edu.fiuba.algo3.entrega_3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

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
import edu.fiuba.algo3.modelo.unidad.iavek.IAVek;
import edu.fiuba.algo3.modelo.unidad.iavek.RegistradorDeAtaques;

public class IAVekTest {
    private ParserTablero parser;
    private VekFactory vekFactory;
    private MechFactory mechFactory;
    private IAVek ia;
    private RegistradorDeAtaques registrador;

    @BeforeEach
    public void setup() {
        this.parser      = new ParserTablero();
        this.vekFactory  = new VekFactory();
        this.mechFactory = new MechFactory();
        this.ia          = new IAVek();
        this.registrador = mock(RegistradorDeAtaques.class);
    }

    @Test
    public void prioridad1_AtacaEdificioAntesQueMechCuandoAmbosEstanAlAlcance() {
        String[] mapa = {
                "--------",
                "--------",
                "---E----",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = new Tablero(mapa, parser);
        Vek saltador = vekFactory.crearSaltador();
        Mech mech = mechFactory.crearMechDeCombate();

        tablero.colocarUnidad(saltador, new Posicion(3, 3));
        tablero.colocarUnidad(mech, new Posicion(3, 4));

        ia.decidir(saltador, tablero).aplicar(saltador, tablero, registrador);

        verify(registrador).registrarAtaque(eq(saltador), any(Direccion.class));
        Casilla objetivo = saltador.casillaAdyacenteEn(capturarDireccion(registrador, saltador), tablero);
        assertEquals(true, objetivo.esEdificio());
    }

    @Test
    public void prioridad2_AtacaMechSiNoPuedeAlcanzarNingunEdificio() {
        String[] mapa = {
                "E-------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = new Tablero(mapa, parser);
        Vek saltador    = vekFactory.crearSaltador();
        Mech mech       = mechFactory.crearMechDeCombate();

        tablero.colocarUnidad(saltador, new Posicion(6, 6));
        tablero.colocarUnidad(mech, new Posicion(6, 5));

        ia.decidir(saltador, tablero).aplicar(saltador, tablero, registrador);

        Direccion dir    = capturarDireccion(registrador, saltador);
        Casilla objetivo = saltador.casillaAdyacenteEn(dir, tablero);
        assertEquals(true, objetivo.tieneMechVivo());
    }

    @Test
    public void prioridad3_SeAcercaAlEdificioSinAtacarCuandoNoLlegaAEdificiosNiMechs() {
        String[] mapa = {
                "E-------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero  = new Tablero(mapa, parser);
        Vek saltador     = vekFactory.crearSaltador();
        Posicion inicial = new Posicion(7, 7);
        tablero.colocarUnidad(saltador, inicial);

        ia.decidir(saltador, tablero).aplicar(saltador, tablero, registrador);

        Posicion finalPos = saltador.posicionEn(tablero);
        assertEquals(true, finalPos.distanciaA(new Posicion(0, 0)) < inicial.distanciaA(new Posicion(0, 0)));
        verifyNoInteractions(registrador);
    }

    @Test
    public void sinEdificiosNiMechsPermaneceEnSuLugarSinAtacar() {
        String[] mapa = {
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero  = new Tablero(mapa, parser);
        Vek saltador     = vekFactory.crearSaltador();
        Posicion inicial = new Posicion(4, 4);
        tablero.colocarUnidad(saltador, inicial);

        ia.decidir(saltador, tablero).aplicar(saltador, tablero, registrador);

        assertEquals(inicial, saltador.posicionEn(tablero));
        verifyNoInteractions(registrador);
    }

    @Test
    public void luciernagaAtacaEdificioALaDistanciaEnLineaRecta() {
        String[] mapa = {
                "--------",
                "--------",
                "--E-----",
                "--------",
                "--------",
                "--------",
                "--------",
                "--------"
        };
        Tablero tablero = new Tablero(mapa, parser);
        Vek luciernaga  = vekFactory.crearLuciernaga();
        tablero.colocarUnidad(luciernaga, new Posicion(2, 6));

        ia.decidir(luciernaga, tablero).aplicar(luciernaga, tablero, registrador);

        verify(registrador).registrarAtaque(eq(luciernaga), any(Direccion.class));
    }

    private Direccion capturarDireccion(RegistradorDeAtaques mockRegistrador, Vek vek) {
        org.mockito.ArgumentCaptor<Direccion> captor =
                org.mockito.ArgumentCaptor.forClass(Direccion.class);
        verify(mockRegistrador).registrarAtaque(eq(vek), captor.capture());
        return captor.getValue();
    }
}
