package Obstaculos;

import Fabricas.Ropero;
import Juego.Colisionador;

public class Escalera extends Obstaculo{

	public Escalera(int x, int y, int ancho, int alto, Ropero roperoParaEscalera) {
		super(x, y, alto, ancho, roperoParaEscalera);
	}

	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

	

}
