package Personajes;

import Estrategias.EstadoBasico;
import Estrategias.EstadoPatrullaAleatoria;
import Fabricas.Ropero;
import Juego.Visitor;

public class Moghera extends Disparador{

	public Moghera(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstadoBasico estrategia) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategia);
		// TODO Auto-generated constructor stub
		estadoOriginal = new EstadoPatrullaAleatoria(this, 4, 200);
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
	public void setEstadoVisual(int i) {
		
	}

	@Override
	public void visitar(Moghera moghera) {
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
	}

	@Override
	public void disparar() {
		// TODO Auto-generated method stub
	}

	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
	}
}
