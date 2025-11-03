package Juego;

import java.util.LinkedList;
import Personajes.Enemigo;

public class Supervivencia extends ModoDeJuego {

	@Override
	protected void checkearGanar(LinkedList<Enemigo> l, int puntaje) {
		
		if (l.isEmpty() && puntaje >= 3000) {
			ganar();
		}
		
		if(l.isEmpty() && puntaje< 3000) {
			perder();
		}
	}

	@Override
	public void actualizar(float tiempoTranscurrido, LinkedList<Enemigo> l, int puntaje) {}

	@Override
	protected void actualizarTiempo(float tiempoTranscurrido) {}
	
	

}
