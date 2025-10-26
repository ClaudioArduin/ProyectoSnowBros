package PowerUps;

import Fabricas.Ropero;
import Juego.ElementoJuego;

public abstract class PowerUp extends ElementoJuego {
	protected int puntaje;
	protected int tiempoEnMapa;
	protected int tiempoEfecto;
	public PowerUp(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}
	
	public int getPuntaje() {
		return puntaje;
	} 
}
