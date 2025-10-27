package Personajes;

import Fabricas.Ropero;

public abstract class Enemigo extends Personaje{
	
	protected EstrategiaDeMovimiento estrategiaActual;
	public Enemigo(int x, int y, int alto, int ancho, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		
	}
	public void setEstrategiaDeMovimiento(EstrategiaDeMovimiento estrategia) {
		this.estrategiaActual = estrategia;
	}

}
