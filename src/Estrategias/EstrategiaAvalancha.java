package Estrategias;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaAvalancha extends EstrategiaDeMovimiento {
	
    private static final int VELOCIDAD = 5;
    private static final int BOLA_DE_NIEVE_ENEMIGO = 3;
    private int direccion = 1; // 1 para derecha, -1 para izquierda 
    
    public void mover(Enemigo enemigo) {
        int nuevaX = enemigo.getX() + (direccion * VELOCIDAD);
        int nuevaY = enemigo.getY() +5;
        enemigo.setY(nuevaY);
        enemigo.setX(nuevaX);
        enemigo.setEstadoVisual(BOLA_DE_NIEVE_ENEMIGO);
    }
    
    public void setDireccion(int direccion) {
        this.direccion = direccion;
    }
    
    @Override
    public int getClaveVisual() {
        // Retornar la clave visual correspondiente a la estrategia avalancha
        return 0; // Cambiar esto según la implementación
    }
    
    public void recibirGolpePared(Enemigo enemigo) {
        direccion=direccion*-1;
    }

    public void chocarConSensorFinDeMapa(Enemigo enemigo){
		enemigo.eliminarme();
	}
    
    public void recibirGolpeParedDestructible(ParedDestructible pared, Enemigo e){
    	pared.eliminarme();
        e.eliminarme();
   }
    
   public void recibirGolpeConTrampa(Enemigo e) {
	   System.out.println("aa");e.eliminarme();}
    
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        // No hacer nada, la avalancha no se ve afectada por Bros
    }
    
    public void recibirChoqueEnemigo(Enemigo enemigo, Enemigo bola) {
    	if(bola!=enemigo){
            bola.eliminarme();
            enemigo.eliminarme();

        }
    }
    
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
		enemigo.getRopero().setEstadoActual(3);
    }
    
}
