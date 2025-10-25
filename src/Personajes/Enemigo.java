package Personajes;

import Fabricas.Ropero;

public abstract class Enemigo extends Personaje{
	
	protected Estado estadoActual;

	public Enemigo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}
	

}
