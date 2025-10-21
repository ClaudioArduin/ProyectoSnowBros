package Obstaculos;

import Fabricas.Ropero;
import Personajes.Personaje;

public class Escalera extends Obstaculo{

	public Escalera(int x, int y, int ancho, int alto, Ropero roperoParaEscalera) {
		super(x, y, alto, ancho, roperoParaEscalera);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
