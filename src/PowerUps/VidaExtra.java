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


public class VidaExtra extends PowerUp{
	public VidaExtra(int x, int y, int alto, int ancho, Ropero ropero,String archivoSonido) {
		super(x, y, alto, ancho, ropero,"powerUp.wav");
	}
	@Override
	public void visitar(Bro b) {
		// TODO Auto-generated method stub
		if(!eliminado) {
			reproducirSonido();
			b.setVida(b.getVida()+1);
			b.setPuntaje(b.getPuntaje()+this.getPuntaje());
			miNivel.marcarParaEliminar((ElementoJuego) this);
			miJuego.eliminarme(this);
			miJuego.setVida(b.getVida());
			miJuego.setPuntaje(b.getPuntaje());
			eliminado=true;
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
