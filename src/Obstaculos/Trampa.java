package Obstaculos;

import Fabricas.Ropero;
import Personajes.Personaje;

public class Trampa extends Obstaculo{

	public Trampa(int x, int y, int ancho, int alto, Ropero roperoParaTrampa) {
		super(x, y, alto, ancho, roperoParaTrampa);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
