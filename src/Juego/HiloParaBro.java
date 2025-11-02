package Juego;

import java.util.LinkedList;

import Personajes.Bro;
import PowerUps.GeneradorRandomPowerUp;

public class HiloParaBro extends Thread {
    private Bro bro;
    private LinkedList<ElementoJuego> elementosDeJuego;
    private LinkedList<Movible> elementosMovibles;
    private Nivel nivel;
    private boolean seguir;
    private int contParaGenerarPowerUpRandom;
    
    public HiloParaBro() {
        elementosDeJuego = new LinkedList<ElementoJuego>();
    }
    public void agregar(Nivel nivel) {
        this.bro = nivel.getBro();
        this.elementosDeJuego = nivel.getElementosJuego();
        this.elementosMovibles = nivel.getMisMovibles();
        this.nivel = nivel; 
    }
    public void eliminarElemento(ElementoJuego e) {
    	elementosDeJuego.remove(e);
    }
    
    public void eliminarMovible(Movible m) {
    	elementosMovibles.remove(m); 
    	elementosDeJuego.remove(m);
    }
    @Override
    public void run() { 
    	seguir = true;
        while (seguir) {
        	nivel.repintarPanel();
        	bro.mover();
            for (Movible e : elementosMovibles) {
                e.mover();
            }
            nivel.verificarColisiones();
            nivel.eliminarPendientes();
            if(contParaGenerarPowerUpRandom % 100000 == 0) nivel.generarPowerUpRandom();
            
            try {
                Thread.sleep(20);
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void parar() {
    	seguir = false;
    }
    public void agregarMovible(Movible m) {
    	elementosMovibles.add(m);
    }
    
    public void agregarElemento(ElementoJuego e) {
    	elementosDeJuego.add(e);
    }
}
