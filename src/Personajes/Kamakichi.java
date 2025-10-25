package Personajes;

import Fabricas.Ropero;
import Juego.Colisionable;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class Kamakichi extends Jefe{

	public Kamakichi(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}


	@Override
	public void mover() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'mover'");
	}


	@Override
	public void chocar(Colisionable colisionable) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(Bro b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(TrollRojo b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void afectar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

	

}
