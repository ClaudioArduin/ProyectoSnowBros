package PowerUps;

import java.util.Timer;
import java.util.TimerTask;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class Rojo extends PowerUp{

	public Rojo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void visitar(Bro b) {
		if (!eliminado) {
			eliminado = true;
	        b.aplicarEfectoDanioTemporal(100, tiempoEfecto); // efecto temporal
	        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
	        miJuego.setPuntaje(b.getPuntaje());
	        miNivel.marcarParaEliminar(this);
	        miJuego.eliminarme(this);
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
