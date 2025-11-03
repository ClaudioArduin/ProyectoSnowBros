package Juego;

import java.util.LinkedList;
import Personajes.Enemigo;

public class Contrareloj extends ModoDeJuego{
	  
	private float tiempoRestante = 90.0f;
	
	@Override
	protected void checkearGanar(LinkedList<Enemigo> l, int puntaje) {
		if (l.isEmpty()) {
			ganar();
		}
	}

	protected void actualizarTiempo(float tiempoTranscurrido) {
        tiempoRestante -= tiempoTranscurrido;
        if (tiempoRestante <= 0) { 
        	perder();
        }
    }
	
	
}
