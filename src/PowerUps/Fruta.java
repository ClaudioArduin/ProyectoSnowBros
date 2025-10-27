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
	public Fruta(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}
	public int getPuntajeFruta() {return puntajeFruta;}
	@Override
	public void visitar(Bro b) {
		b.setPuntaje(b.getPuntaje()+getPuntaje()+getPuntajeFruta());
		miNivel.marcarParaEliminar((ElementoJuego) this);
		miJuego.eliminarme(this);
		miJuego.setPuntaje(b.getPuntaje());
	}

	@Override
	public void visitar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(TrollRojo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

	
}
