package Plataforma;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class PlataformaQuebradiza extends Plataforma {

	public PlataformaQuebradiza(int x, int y, int ancho, int alto, Ropero roperoParaQuebradiza) {
		super(x,y,alto,ancho,roperoParaQuebradiza);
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
