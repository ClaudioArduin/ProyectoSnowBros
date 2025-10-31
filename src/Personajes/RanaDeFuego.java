package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;



public class RanaDeFuego extends Enemigo implements Transformable{

	public RanaDeFuego(int x, int y, int ancho, int alto, Ropero roperoParaRanaDeFuego,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, roperoParaRanaDeFuego, estrategiaActual);
		this.estrategiaActual=estrategiaActual;	
	}

	

	@Override
	public void mover() {
		// TODO Auto-generated method stub

	}

	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
		b.setX(0);
		b.setY(0);
		miJuego.setVida(b.getVida());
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

	@Override
	protected void setEstadoVisual(int i) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
	}
}
