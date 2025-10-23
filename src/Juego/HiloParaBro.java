package Juego;

import Personajes.Bro;

public class HiloParaBro extends Thread {
    private Bro bro;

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
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
