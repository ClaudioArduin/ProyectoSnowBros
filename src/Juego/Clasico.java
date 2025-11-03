package Juego;

import java.util.LinkedList;
import Personajes.Enemigo;

public class Clasico extends ModoDeJuego {
	
	public Clasico() {}

	@Override
	protected void checkearGanar(LinkedList<Enemigo> l, int puntaje) {
		if (l.isEmpty()) {
			ganar();
		}
	}

	@Override
	protected void actualizarTiempo(float tiempoTranscurrido) {}
}
