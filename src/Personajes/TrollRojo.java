package Personajes;

import Fabricas.Ropero;

public class TrollRojo extends Enemigo implements Transformable{

	public TrollRojo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
