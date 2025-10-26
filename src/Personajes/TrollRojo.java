package Personajes;

import Fabricas.Ropero;
import Juego.Colisionable;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class TrollRojo extends Enemigo implements Transformable{
	int velocidad;
	public TrollRojo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		//velocidadX = 5;
	}

	

	public void mover() {
		
	}
	@Override
	public void chocar(Colisionable c) {
		c.afectar(this);
	}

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