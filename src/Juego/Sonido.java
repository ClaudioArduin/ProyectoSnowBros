package Juego;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class Sonido {

    private Clip clip;

    public Sonido(String nombreArchivo) {
        try {
            URL url = getClass().getResource("/RecursosSonidos/" + nombreArchivo);
            if (url == null) {
                System.err.println("No se encontró el archivo de sonido: " + nombreArchivo);
                return;
            }
            AudioInputStream audioIn = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(audioIn);

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void reproducir() {
        if (clip != null) {
            if (clip.isRunning()) {
                clip.stop();
            }
            clip.setFramePosition(0);
            clip.start();
        }
    }

    public void detener() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
        }
    }
}
