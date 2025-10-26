package Personajes;

import Fabricas.Ropero;
import Juego.Colisionable;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class Fantasma extends Enemigo {

	public Fantasma(int x, int y, int ancho, int alto, Ropero roperoParaFantasma) {
		super(x,y,alto,ancho,roperoParaFantasma);
	}

	

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'mover'");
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
