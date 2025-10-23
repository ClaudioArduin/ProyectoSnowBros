package Proyectil;

import Fabricas.Ropero;
import Juego.Movible;
import Juego.ElementoJuego;

public abstract class Proyectil extends ElementoJuego implements Movible {
	
	public Proyectil(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}
}
