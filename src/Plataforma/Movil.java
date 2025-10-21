package Plataforma;

import Fabricas.Ropero;
import Juego.Movible;
import Personajes.Personaje;

public class Movil extends Plataforma implements Movible {

	public Movil(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
