package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoCongelado extends EstadoBasico {
	
	protected Enemigo enemigo;

    public void mover() {
    	enemigo.setY(enemigo.getY() + (1 * enemigo.getVelocidadY()));
    }

    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
    
    public void recibirColisionConBro(Bro bro) {
        final int DERECHA = 1;
        final int IZQUIERDA = -1;
        EstadoAvalancha estrategiaAvalancha= new EstadoAvalancha();
        if (bro.getX()<enemigo.getX()) {
            estrategiaAvalancha.setDireccion(DERECHA);    
        } else {
            estrategiaAvalancha.setDireccion(IZQUIERDA);
        }  
        enemigo.setEstrategiaDeMovimiento(estrategiaAvalancha);
    }

	public void setEnemigo(Enemigo e) {
		enemigo = e;
		
	}   
	public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
}
