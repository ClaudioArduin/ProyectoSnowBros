package Proyectil;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoBomba extends Proyectil{
	
	public DisparoBomba(int x, int y, int ancho, int alto, Ropero ropero) {
		super(x, y, ancho, alto, ropero);
	}

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void notificarObserver() {
		
	}

	@Override
	public void afectar(Bro b) {
		b.disminuirVida();
		miNivel.marcarParaEliminar((ElementoJuego) this);
		miJuego.eliminarme(this);
		miJuego.setVida(b.getVida());
	}

	@Override
	public void afectar(TrollAmarillo b) {}

	@Override
	public void afectar(TrollRojo b) {}

	@Override
	public void afectar(Calabaza b) {}

	@Override
	public void afectar(RanaDeFuego b) {}

	@Override
	public void afectar(Fantasma b) {}

	@Override
	public void afectar(Jefe b) {}

}
