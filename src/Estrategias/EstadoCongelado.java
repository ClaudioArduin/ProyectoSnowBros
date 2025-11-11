package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoCongelado extends EstadoBasico {
	
	
	
	public EstadoCongelado(Enemigo e) {
		enemigo=e;
		e.darPuntaje();
	}

    public void mover() {
    	//enemigo.setY(enemigo.getY() + (1 * enemigo.getVelocidadY()));
    }
    
    public void recibirColisionConBro(Bro bro) {
    	System.out.println("aasasasasas");
        final int DERECHA = 1;
        final int IZQUIERDA = -1;
        EstadoAvalancha estrategiaAvalancha= new EstadoAvalancha(enemigo);
        if (bro.getX()<enemigo.getX()) {
            estrategiaAvalancha.setDireccion(DERECHA);    
        } else {
            estrategiaAvalancha.setDireccion(IZQUIERDA);
        }  
        enemigo.setEstado(estrategiaAvalancha);
    }
   
	public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
}
