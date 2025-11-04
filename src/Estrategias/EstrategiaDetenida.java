package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaDetenida extends EstrategiaDeMovimiento{

	@Override
	public void mover(Enemigo enemigo) {
		// TODO Auto-generated method stub
	}

	@Override
	public int getClaveVisual() {
		// TODO Auto-generated method stub
		return 0;
	}
	public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
		// No hacer nada, el enemigo está detenido , y no tiene sentido de ser
		
    }

	
	
}