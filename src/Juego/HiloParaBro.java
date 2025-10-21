package Juego;

import Personajes.Bro;

public class HiloParaBro extends Thread {
    private Bro bro;

    public HiloParaBro(Bro bro) {
        this.bro = bro; // guardamos la referencia al nivel
    }

    @Override
    public void run() {
        while (true) {
        	bro.mover();
            bro.notificarObserver();
            System.out.println("Hilo ejecutando: x=" + bro.getX() + " y=" + bro.getY());
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
