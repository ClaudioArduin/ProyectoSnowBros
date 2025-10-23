package Juego;

import java.util.LinkedList;

import Plataforma.Movil;

public class HiloPlataformaMovil extends Thread{
	protected LinkedList<Movil> listaPlataformasMoviles;
	
    public HiloPlataformaMovil() {
    	listaPlataformasMoviles = new LinkedList<Movil>();
    }
    
    public void agregar(Movil m) {
    	listaPlataformasMoviles.addLast(m);
    } 

    @Override
    public void run() {
        while (true && !listaPlataformasMoviles.isEmpty() ) {  
        	for(Movil m : listaPlataformasMoviles) {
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
