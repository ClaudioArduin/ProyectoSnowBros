package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Pared extends Obstaculo {

	public Pared(int x, int y, int ancho, int alto, Ropero roperoParaPared) {
		super(x, y, alto, ancho, roperoParaPared);
	}
	

	@Override
	public void visitar(Bro b) {	
		if(b.getVelocidadY()>=0) b.setChoqueConPared(this);
	}

	@Override
	public void visitar(TrollAmarillo b) {
		b.setChoqueConPared();
		
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueConPared();
	}
	@Override
	public void visitar(Calabaza b) {
		b.setChoqueConPared();
		
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueConPared();
	}
	@Override
	public void visitar(Fantasma b) {
		b.setChoqueConPared();	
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
