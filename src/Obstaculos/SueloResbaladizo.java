package Obstaculos;

import Fabricas.Ropero;
import Juego.Colisionador;

public class SueloResbaladizo extends Obstaculo{

	public SueloResbaladizo(int x, int y, int ancho, int alto, Ropero roperoParaSueloResbaladizo) {
		super(x, y, alto, ancho, roperoParaSueloResbaladizo);
	}

	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}



}
