package Personajes;

import Fabricas.Ropero;

public class Fantasma extends Enemigo {

	public Fantasma(int x, int y, int ancho, int alto, Ropero roperoParaFantasma) {
		super(x,y,alto,ancho,roperoParaFantasma);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
