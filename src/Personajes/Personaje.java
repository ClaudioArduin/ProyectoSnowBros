package Personajes;

import Fabricas.Ropero;
import Juego.Colisionador;
import Juego.ElementoJuego;
import Juego.Movible;

public abstract class Personaje extends ElementoJuego implements Colisionador, Movible {
	
	protected int velocidadX, velocidadY;

	public Personaje(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}

}