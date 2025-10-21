package Obstaculos;

import Fabricas.Ropero;
import Personajes.Personaje;

public class SueloResbaladizo extends Obstaculo{

	public SueloResbaladizo(int x, int y, int ancho, int alto, Ropero roperoParaSueloResbaladizo) {
		super(x, y, alto, ancho, roperoParaSueloResbaladizo);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
