package Personajes;

import Fabricas.Ropero;

public class TrollAmarillo extends Enemigo implements Transformable{

	public TrollAmarillo(int x, int y, int ancho, int alto, Ropero roperoParaTrollAmarillo) {
		super(x,y,alto, ancho, roperoParaTrollAmarillo);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
