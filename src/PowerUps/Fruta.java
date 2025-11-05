package PowerUps;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Fruta extends PowerUp{
	protected int puntajeFruta=500;

	public Fruta(int x, int y, int alto, int ancho, Ropero ropero, String archivoSonido) {
		// TODO Auto-generated constructor stub
		super(x, y, alto, ancho,ropero, "powerUp.wav");
	}
	public int getPuntajeFruta() {return puntajeFruta;}
	@Override
	public void visitar(Bro b) {
		if(!eliminado) {
			b.setPuntaje(b.getPuntaje()+getPuntaje()+getPuntajeFruta());
			miNivel.marcarParaEliminar((ElementoJuego) this);
			miJuego.eliminarme(this);
			miJuego.setPuntaje(b.getPuntaje());
		}
	}

	@Override
	public void visitar(TrollAmarillo b) {}
	@Override
	public void visitar(TrollRojo b) {}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}
}
