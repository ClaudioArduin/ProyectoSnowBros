package Plataforma;

import Fabricas.Ropero;
import Juego.Colisionador;
import Juego.Movible;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class PlataformaMovil extends Plataforma implements Movible {

	public PlataformaMovil(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'mover'");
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
