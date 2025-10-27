package Plataforma;

import Fabricas.Ropero;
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
	public void visitar(Bro b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(TrollRojo b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}



	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}



	




}
