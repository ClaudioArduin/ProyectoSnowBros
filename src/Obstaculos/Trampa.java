package Obstaculos;

import Fabricas.Ropero;
import Juego.Colisionador;

public class Trampa extends Obstaculo{

	public Trampa(int x, int y, int ancho, int alto, Ropero roperoParaTrampa) {
		super(x, y, alto, ancho, roperoParaTrampa);
	}

	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

	
	

}
