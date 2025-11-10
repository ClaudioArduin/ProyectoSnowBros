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


public class VidaExtra extends PowerUp{
	public VidaExtra(int x, int y, int alto, int ancho, Ropero ropero,String archivoSonido, int p) {
		super(x, y, alto, ancho, ropero,"powerUp.wav", p);
	}
	@Override
	public void visitar(Bro b) {
			reproducirSonido();
			b.setVida(b.getVida()+1);
			b.aumentarPuntaje(this.getPuntaje());
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
			miJuego.setVida(b.getVida());
			miJuego.setPuntaje(b.getPuntaje());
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
