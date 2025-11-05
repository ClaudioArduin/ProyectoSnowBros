package PowerUps;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Juego.*;
public abstract class PowerUp extends ElementoJuego {
	protected int puntaje=300;
	protected float tiempoEnMapa=4f;
	protected int tiempoEfecto=5000;
	protected boolean eliminado;
	protected Sonido sonido;
	public PowerUp(int x, int y,int alto, int ancho, Ropero ropero, String archivoSonido) {
		super(x,y,alto,ancho, ropero);
		eliminado= false;
		this.sonido = new Sonido(archivoSonido);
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
    public void reproducirSonido() {
        if (sonido != null) {
            sonido.reproducir();
        }
    }
}
