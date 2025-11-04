package Juego;

import java.util.LinkedList;

import Personajes.Bro;
import Personajes.Enemigo;
import PowerUps.GeneradorRandomPowerUp;

public class HiloParaBro extends Thread {
    private Bro bro;
    private LinkedList<ElementoJuego> elementosDeJuego;
    private LinkedList<Movible> elementosMovibles;
    private Nivel nivel;
    private boolean seguir;
    private int contParaGenerarPowerUpRandom;
    private static final float tiempoTranscurrido = 0.020f;
    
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
    	ModoDeJuego modo = nivel.getModoDeJuego();
        while (seguir) {
        	if (modo.getJuegoActivo()) {
        		
        		bro.mover();
        		for (Movible e : elementosMovibles) {
        			e.mover();
        		}
        		nivel.verificarColisiones();
        		nivel.actualizar(tiempoTranscurrido);
        		nivel.eliminarPendientes();
        		if(contParaGenerarPowerUpRandom % 10000 == 0) nivel.generarPowerUpRandom();
        		if (!nivel.getPendientes().isEmpty()) {
        			elementosMovibles.addAll(nivel.getPendientes());
        	        nivel.getPendientes().clear(); // Limpia la lista de espera
        	    }
        		
        	}
        	nivel.repintarPanel();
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
