package edu.fiuba.algo3.vistas;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import javafx.scene.control.Button;

public class GestorMusica {

    private static final String RUTA_MUSICA = "/musica/tema_principal.wav";

    private Clip clip;
    private EstadoMusica estado;

    public GestorMusica() {
        this.estado = cargarClip();
    }

    private EstadoMusica cargarClip() {
        try (InputStream raw = getClass().getResourceAsStream(RUTA_MUSICA)) {
            if (raw == null) {
                System.err.println("No se encontró el archivo de música: " + RUTA_MUSICA);
                return new MusicaSinAudio();
            }
            try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(new BufferedInputStream(raw))) {
                this.clip = AudioSystem.getClip();
                this.clip.open(audioStream);
                this.clip.loop(Clip.LOOP_CONTINUOUSLY);
                return new MusicaReproduciendo();
            }
        } catch (Exception e) {
            System.err.println("Error al cargar música: " + e.getMessage());
            return new MusicaSinAudio();
        }
    }

    public void alternar(Button boton) {
        estado.alternar(this, boton);
    }

    public void sincronizarBoton(Button boton) {
        estado.sincronizarBoton(boton);
    }

    private void cambiarEstado(EstadoMusica nuevoEstado) {
        this.estado = nuevoEstado;
    }

    private interface EstadoMusica {
        void alternar(GestorMusica gestor, Button boton);
        void sincronizarBoton(Button boton);
    }

    private class MusicaReproduciendo implements EstadoMusica {
        @Override
        public void alternar(GestorMusica gestor, Button boton) {
            clip.stop();
            EstadoMusica pausada = new MusicaPausada();
            gestor.cambiarEstado(pausada);
            pausada.sincronizarBoton(boton);
        }

        @Override
        public void sincronizarBoton(Button boton) {
            boton.setText("🔊 Pausar Música");
        }
    }

    private class MusicaPausada implements EstadoMusica {
        @Override
        public void alternar(GestorMusica gestor, Button boton) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            EstadoMusica reproduciendo = new MusicaReproduciendo();
            gestor.cambiarEstado(reproduciendo);
            reproduciendo.sincronizarBoton(boton);
        }

        @Override
        public void sincronizarBoton(Button boton) {
            boton.setText("🔇 Reanudar Música");
        }
    }

    private static class MusicaSinAudio implements EstadoMusica {
        @Override
        public void alternar(GestorMusica gestor, Button boton) {
            // No hay pista cargada
        }

        @Override
        public void sincronizarBoton(Button boton) {
            boton.setText("🔇 Sin Música");
            boton.setDisable(true);
        }
    }
}