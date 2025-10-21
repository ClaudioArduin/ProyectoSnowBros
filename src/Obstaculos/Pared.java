package Obstaculos;

import Fabricas.Ropero;
import Personajes.Personaje;

public class Pared extends Obstaculo {

	public Pared(int x, int y, int ancho, int alto, Ropero roperoParaPared) {
		super(x, y, alto, ancho, roperoParaPared);
	}
 
	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
