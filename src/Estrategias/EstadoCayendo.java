package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoCayendo extends EstadoBasico {
	
	protected Enemigo enemigo;
 
    public void mover() {
        enemigo.setY(enemigo.getY() + (1 * enemigo.getVelocidadY()));
        if(enemigo.getDireccion()==1) {
        	enemigo.setEstadoVisual(6);
        }
        else {
        	enemigo.setEstadoVisual(7);
        }
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
		
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve() {
        enemigo.setEstrategiaDeMovimiento(new EstadoSemiCongelado());

    }
    
    
    public void chocarConPlataforma() {
        enemigo.setEstrategiaDeMovimiento(enemigo.getEstrategiaOriginal());
        enemigo.setEnSuelo(true);
    }
    public void chocarConSensor(){}
    
	public void setEnemigo(Enemigo e) {
		enemigo = e;
		
	}
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
	}
	
}