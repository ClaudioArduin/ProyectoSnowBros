package Obstaculos;

import Fabricas.Ropero;
import Personajes.Personaje;

public class ParedDestructible extends Obstaculo{

	public ParedDestructible(int x, int y, int ancho, int alto, Ropero roperoParaParedDestructible) {
		super(x, y, alto, ancho, roperoParaParedDestructible);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
