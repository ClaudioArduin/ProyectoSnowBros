package Juego;

public abstract class ModoDeJuego {
	protected Juego miJuego;
	public ModoDeJuego() {
	}
	public void perder() {
		miJuego.perder();
	}
	public void setJuego(Juego j) {
		miJuego=j;
	}
	
}
