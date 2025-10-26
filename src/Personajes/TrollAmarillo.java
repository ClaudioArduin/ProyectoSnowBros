package Personajes;

import Fabricas.Ropero;
import Juego.Colisionable;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class TrollAmarillo extends Enemigo implements Transformable{

	public TrollAmarillo(int x, int y, int ancho, int alto, Ropero roperoParaTrollAmarillo) {
		super(x,y,alto, ancho, roperoParaTrollAmarillo);
	}

	@Override
	public void mover() {
		// TODO Auto-generated method stub
	}

	@Override
	public void chocar(Colisionable c) {
		c.afectar(this);
	}

	@Override
	public void afectar(Bro b) {
		b.disminuirVida();
		miNivel.agregarAListaParaEliminarElementos(this);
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
