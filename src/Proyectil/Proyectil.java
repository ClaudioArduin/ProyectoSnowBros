package Proyectil;

import Fabricas.Ropero;
import Juego.Movible;
import Juego.ElementoJuego;

public abstract class Proyectil extends ElementoJuego implements Movible {
	
	protected int tiempoDeVida, velocidad;
	protected boolean estaVivo;
	
	public Proyectil(int x, int y, int alto, int ancho, Ropero ropero, int direccion) {
		super(x, y, alto, ancho, ropero);
	}
}
