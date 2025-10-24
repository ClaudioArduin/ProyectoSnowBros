package Obstaculos;

import Fabricas.Ropero;
import Juego.Colisionador;

public class Pared extends Obstaculo {

	public Pared(int x, int y, int ancho, int alto, Ropero roperoParaPared) {
		super(x, y, alto, ancho, roperoParaPared);
	}

	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}
 
	
}
