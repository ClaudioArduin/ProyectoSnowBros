package Juego;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Sonido {

    private static final Map<String, Clip> CLIPS = new ConcurrentHashMap<>();
    private final Clip clip;
    
    public Sonido(String nombreArchivo) {
        clip = CLIPS.computeIfAbsent(nombreArchivo, Sonido::cargar);
    }

    private static Clip cargar(String nombreArchivo) {
        URL url = Sonido.class.getResource("/RecursosSonidos/" + nombreArchivo);
        if (url == null) {
            System.err.println("No se encontró el archivo de sonido: " + nombreArchivo);
            return null;
        }
        try (AudioInputStream audioIn = AudioSystem.getAudioInputStream(url)) {
            Clip nuevo = AudioSystem.getClip();
            nuevo.open(audioIn);
            return nuevo;
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
            return null;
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