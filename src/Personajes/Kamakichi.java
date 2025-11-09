package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Fabricas.Ropero;
import Juego.Visitor;

public class Kamakichi extends Jefe{

	public Kamakichi(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstrategiaDeMovimiento estrategia) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategia);
		// TODO Auto-generated constructor stub
	}


	@Override
	public void mover() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'mover'");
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
	public void setEstadoVisual(int i) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
	}
}
