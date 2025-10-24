package Juego;

import java.util.LinkedList;

import Plataforma.PlataformaMovil;

public class HiloPlataformaMovil extends Thread{
	protected LinkedList<PlataformaMovil> listaPlataformasMoviles;
	
    public HiloPlataformaMovil() {
    	listaPlataformasMoviles = new LinkedList<PlataformaMovil>();
    }
    
    public void agregar(PlataformaMovil m) {
    	listaPlataformasMoviles.addLast(m);
    } 

    @Override
    public void run() {
        //true debe cambia por enMovimiento"depende de posion verde"
        while (true) {  
            if( !listaPlataformasMoviles.isEmpty() )
        	for(PlataformaMovil m : listaPlataformasMoviles) {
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
