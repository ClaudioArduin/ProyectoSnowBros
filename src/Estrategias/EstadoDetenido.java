package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoDetenido extends EstadoBasico{
	
	protected Enemigo enemigo;

	public void mover() {
	}

	@Override
	public int getClaveVisual() {
		return 0;
	}
	
	public void recibirColisionConBro(Bro bro) {
		// No hacer nada, el enemigo está detenido , y no tiene sentido de ser
		
    }
	@Override
	public void recibirImpactoDeNieve() {
	    enemigo.setEstrategiaDeMovimiento(new EstadoSemiCongelado());
	    enemigo.setCongelado(true);
	    enemigo.reproducirSonidoChoque();
	}

	public void setEnemigo(Enemigo e) {
		enemigo=e;
	}
	public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }

}