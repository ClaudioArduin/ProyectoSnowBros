package PowerUps;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Fruta extends PowerUp{
	protected int puntajeFruta=500;

	public Fruta(int x, int y, int alto, int ancho, Ropero ropero, String archivoSonido, int p) {
		super(x, y, alto, ancho,ropero, "powerUp.wav", p);
	}
	@Override
	public void visitar(Bro b) {
		
			reproducirSonido();
			b.aumentarPuntaje(this.getPuntaje());
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
			miJuego.setPuntaje(b.getPuntaje());
	}
	public int getPuntajeFruta() {
		return puntajeFruta;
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
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

}
