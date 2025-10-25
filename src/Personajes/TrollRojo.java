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
