package Estrategias;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoAvalancha extends EstadoBasico {
	
    private static final int VELOCIDAD = 5;
    private static final int BOLA_DE_NIEVE_ENEMIGO = 3;
    private int direccion = 1; // 1 para derecha, -1 para izquierda 
    protected Enemigo enemigo;
    
    public EstadoAvalancha(Enemigo e) {
    	enemigo=e;
    }
    
    public void mover() {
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
    
    public void recibirGolpePared() {
        direccion=direccion*-1;
    }

    public void chocarConSensorFinDeMapa(){
		enemigo.eliminarme();
	}
    
    public void recibirGolpeParedDestructible(ParedDestructible pared){
    	pared.eliminarme();
        enemigo.eliminarme();
   }
    
   public void recibirGolpeConTrampa() {
	   System.out.println("aa");
	   enemigo.eliminarme();}
    
    public void recibirColisionConBro(Bro bro) {
        // No hacer nada, la avalancha no se ve afectada por Bros
    }
    
    public void recibirChoqueEnemigo(Enemigo enemigo, Enemigo bola) {
    	if(bola!=enemigo){
            bola.eliminarme();
            enemigo.eliminarme();

        }
    }
    public void setEnemigo(Enemigo e) {
    	enemigo= e;
    }
    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
		enemigo.getRopero().setEstadoActual(3);
    }
    
}
