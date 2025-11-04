package PowerUps;

import java.util.Timer;
import java.util.TimerTask;
import Fabricas.Ropero;
import Juego.ElementoJuego;

public abstract class PowerUp extends ElementoJuego {
	protected int puntaje=300;
	protected float tiempoEnMapa=4f;
	protected int tiempoEfecto=10000;
	protected boolean eliminado;
	public PowerUp(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		eliminado= false;
	}
	
	public void actualizar(float tiempoTranscurrido) {
		if (eliminado) { return;}
		tiempoEnMapa -= tiempoTranscurrido;
		if (tiempoEnMapa <= 0) {
			eliminado = true;
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
		}
	}
	
	public int getPuntaje() {
		return puntaje;
	} 
}
