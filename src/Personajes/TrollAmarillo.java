package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;

public class TrollAmarillo extends Enemigo implements Transformable{

	public TrollAmarillo(int x, int y, int ancho, int alto, Ropero roperoParaTrollAmarillo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto, ancho, roperoParaTrollAmarillo, estrategiaActual);
		this.estrategiaActual=estrategiaActual;	
	}
	
	@Override
	protected void setEstadoVisual(int i) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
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


}
