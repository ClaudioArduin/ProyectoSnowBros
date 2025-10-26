package PowerUps;

import Fabricas.Ropero;
import Juego.Colisionador;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class VidaExtra extends PowerUp{

	public VidaExtra(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void afectar(Bro b) {
		// TODO Auto-generated method stub
		b.setVida(b.getVidas()+1);
		b.setPuntaje(b.getPuntaje()+this.getPuntaje());
		miNivel.marcarParaEliminar((ElementoJuego) this);
		miJuego.eliminarme(this);
		miJuego.setVida(b.getVidas());
		miJuego.setPuntaje(b.getPuntaje());
	}
	@Override
	public void afectar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(TrollRojo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Jefe b) {
		// TODO Auto-generated method stub
		
	}
}
