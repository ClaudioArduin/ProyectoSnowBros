package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoDetenido extends EstadoBasico{
	
	
	
	public EstadoDetenido(Enemigo e) {
		enemigo=e;
	}

	public void mover() {
	}
	
	public void recibirColisionConBro(Bro bro) {
		// No hacer nada, el enemigo está detenido , y no tiene sentido de ser
		
    }
	@Override
	public void recibirImpactoDeNieve(int dano) {
	    enemigo.setEstado(new EstadoSemiCongelado(enemigo));
	    enemigo.setCongelado(true);
	    enemigo.reproducirSonidoChoque();
	}
	public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
	
}