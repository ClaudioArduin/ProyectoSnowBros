package Personajes;

import Estrategias.EstadoBasico;
import Fabricas.Ropero;
import Juego.Visitor;

public class Moghera extends Jefe{

	public Moghera(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstadoBasico estrategia) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategia);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void mover() {
		estadoActual.mover();
	}

	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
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
	public void setEstadoVisual(int i) {
		
	}

	@Override
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

}
