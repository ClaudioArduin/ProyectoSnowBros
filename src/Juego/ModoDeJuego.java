package Juego;

import java.util.LinkedList;

import Personajes.Enemigo;

public abstract class ModoDeJuego {
	protected Juego miJuego;
	protected boolean juegoActivo = true;
	 
	public ModoDeJuego() {}
	
	public void perder() {
		juegoActivo = false;
		miJuego.perder();
	}
	public void ganar() {
		juegoActivo = false;
		miJuego.ganar();
	}
	public void setJuego(Juego j) {
		miJuego=j;
	}
	public boolean getJuegoActivo() {
		return juegoActivo;
	}
	public void activarJuego() {
		juegoActivo = true;
	}

	
	public void actualizar(float tiempoTranscurrido, LinkedList<Enemigo> l, int puntaje) {
        if (!juegoActivo) { return;}
        checkearGanar(l, puntaje);
        if (juegoActivo) {
        	this.actualizarTiempo(tiempoTranscurrido);
        }
	}
	
	protected abstract void actualizarTiempo(float tiempoTranscurrido);
	
	protected abstract void checkearGanar(LinkedList<Enemigo> l, int puntaje);
	
}
