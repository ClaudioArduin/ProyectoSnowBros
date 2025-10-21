package Juego;

import java.util.LinkedList;

import Personajes.Bro;

public class HiloMovibles extends Thread {
	protected LinkedList<Movible> listaMovibles;
	
	    public HiloMovibles() {
	    	listaMovibles = new LinkedList<Movible>();
	    }
	    
	    public void agregar(Movible m) {
	    	listaMovibles.addLast(m);
	    } 

	    @Override
	    public void run() {
	        while (true && !listaMovibles.isEmpty()) {  
	        	for(Movible m : listaMovibles) {
	        		m.mover();
	        		m.notificarObserver();
	        	}
	            try {
	                Thread.sleep(20);
	            } 
	            catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
}
