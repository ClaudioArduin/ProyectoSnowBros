package Estrategias;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public abstract class EstrategiaDeMovimiento {
    public abstract void mover(Enemigo enemigo);
    public abstract int getClaveVisual();
    public  void recibirGolpePared(Enemigo enemigo){
        // Por defecto, no hacer nada.
    }
    public void recibirGolpeParedDestructible(ParedDestructible pared, Enemigo e){
    	 // Por defecto, no hacer nada
    }
    public void recibirImpactoDeNieve(Enemigo enemigo) {
        // Por defecto, no hacer nada.
    }
    public abstract void recibirColisionConBro(Enemigo enemigo, Bro bro) ;
    
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    public void recibirChoqueEnemigo(Enemigo enemigo, Enemigo enemigo2) {
    	
    }
}