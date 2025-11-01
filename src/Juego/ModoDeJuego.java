package Juego;

import java.util.LinkedList;

import Personajes.Enemigo;

public abstract class ModoDeJuego {
	protected Juego miJuego;
	public ModoDeJuego() {}
	
	public void perder() {
		miJuego.perder();
	}
	public void ganar() {
		 miJuego.ganar();
	}
	public void setJuego(Juego j) {
		miJuego=j;
	}
	protected abstract void checkearGanar(LinkedList<Enemigo> l);
	
}
