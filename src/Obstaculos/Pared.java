package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Pared extends Obstaculo {

	public Pared(int x, int y, int ancho, int alto, Ropero roperoParaPared) {
		super(x, y, alto, ancho, roperoParaPared);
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
		b.cambiarSentido();
		
		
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
