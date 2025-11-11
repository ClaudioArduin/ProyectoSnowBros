package Juego;

import java.util.LinkedList;

import Personajes.Bro;

public class HiloParaBro extends Thread {
    private Bro bro;
    private LinkedList<ElementoJuego> elementosDeJuego;
    private LinkedList<Movible> elementosMovibles;
    private Nivel nivel;
    private boolean seguir;
    private int contParaGenerarPowerUpRandom;
    private static final float tiempoTranscurrido = 0.020f;
    private boolean primerCiclo;
    
    public HiloParaBro() {
        elementosDeJuego = new LinkedList<ElementoJuego>();
        primerCiclo=true;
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
        		if(!nivel.getMisMovibles().isEmpty()) {
        			LinkedList<Movible> moviblesCopia;
        			synchronized (nivel.getMisMovibles()) {
        				moviblesCopia = new LinkedList<>(nivel.getMisMovibles());
        			}
        			for (Movible e : moviblesCopia) {
        				e.mover();
        			}
        		}
        		if(!primerCiclo) {
        			nivel.verificarColisiones();
            		nivel.actualizar(tiempoTranscurrido);
            		nivel.eliminarPendientes();

            		if((contParaGenerarPowerUpRandom % 100) == 0)	nivel.generarPowerUpRandom();
            		
        		}
        		
        		nivel.actualizarListas();
        	}
        	primerCiclo=false;
        	nivel.repintarPanel();
        	contParaGenerarPowerUpRandom++;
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
