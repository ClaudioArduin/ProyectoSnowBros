package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaDetenida extends EstrategiaDeMovimiento{

	@Override
	public void mover(Enemigo enemigo) {
	}

	@Override
	public int getClaveVisual() {
		return 0;
	}
	
	public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
		// No hacer nada, el enemigo está detenido , y no tiene sentido de ser
		
    }
	@Override
	public void recibirImpactoDeNieve(Enemigo enemigo) {
	    enemigo.setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
	    enemigo.setCongelado(true);
	    enemigo.reproducirSonidoChoque();
	}

}