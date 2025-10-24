package Juego;

import java.util.LinkedList;

import Personajes.Bro;
import Personajes.Enemigo;
import Plataforma.PlataformaMovil;

public class HiloParaBro extends Thread {
    private Bro bro;

    /* COMENTO PQ CREO QUE SOLO DEBE HABER UN HILO SINO ES ASI POR LAS DUDAS DEJO LO DE SANTI 2/2
    public HiloParaBro() {
    }
    public void agregar(Bro bro) {
        this.bro = bro;
    }
    @Override
    public void run() {
        while (true) {  
        	bro.mover();
            bro.notificarObserver();
            try {
                Thread.sleep(60);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
      DE ACA ÁRA ABAJO ES MIO  */
    private LinkedList<ElementoJuego> elementosDeJuego;
    private LinkedList<Movible> elementosMovibles;
    private Nivel nivel;
    public HiloParaBro() {
        elementosDeJuego = new LinkedList<ElementoJuego>();
    }
    public void agregar(Nivel nivel) {
        this.bro = nivel.getBro();
        this.elementosDeJuego = nivel.getElementosJuego();
        this.elementosMovibles = nivel.getMisMovibles();
        this.nivel = nivel; 
    }
    @Override
    public void run() {
        while (true) {  
            for (ElementoJuego e : elementosDeJuego) {
                e.notificarObserver();
            } 
        	bro.mover();
            bro.notificarObserver();
            for (Movible e : elementosMovibles) {
                e.mover();
                e.notificarObserver();
            }
            nivel.verificarColisiones();
            
            try {
                Thread.sleep(60);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
