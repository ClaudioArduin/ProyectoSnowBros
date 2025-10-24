package Plataforma;

import Fabricas.Ropero;
import Juego.ElementoJuego;

public abstract class Plataforma extends ElementoJuego {

	public Plataforma(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}
	
}
