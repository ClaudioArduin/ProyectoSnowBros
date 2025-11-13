package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoCayendo extends EstadoBasico {
	
	
    public void mover() {
        enemigo.setY(enemigo.getY() + 10);
        if(enemigo.getDireccion()==1) {
        	enemigo.setEstadoVisual(6);
        }
        else {
        	enemigo.setEstadoVisual(7);
        }
    }
    
    public void setEnemigo(Enemigo e) {
    	enemigo= e;
    }
    
    public void recibirImpactoDeNieve() {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
    }
    
    public void chocarConPlataforma() {
        enemigo.setEstado(enemigo.getEstadoOriginal());
        enemigo.setEnSuelo(true);
    }
    
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();

	}
	
}