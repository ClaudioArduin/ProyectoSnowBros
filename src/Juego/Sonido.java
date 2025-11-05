package Juego;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class Sonido {

    private Clip clip;

    /**
     * Constructor: recibe el nombre del archivo de sonido dentro del paquete RecursosSonidos
     * @param nombreArchivo nombre del archivo con extensión (ej: "powerup.wav")
     */
    public Sonido(String nombreArchivo) {
        try {
            // Se obtiene el recurso desde el paquete
            URL url = getClass().getResource("/RecursosSonidos/" + nombreArchivo);
            if (url == null) {
                System.err.println("No se encontró el archivo de sonido: " + nombreArchivo);
                return;
            }

            // Se carga el audio en un Clip
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioIn);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reproduce el sonido desde el inicio
     */
    public void reproducir() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop(); // detener si ya se estaba reproduciendo
            }
            clip.setFramePosition(0); // volver al inicio
            clip.start();
        }
    }

    /**
     * Detiene la reproducción del sonido
     */
    public void detener() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }
}
