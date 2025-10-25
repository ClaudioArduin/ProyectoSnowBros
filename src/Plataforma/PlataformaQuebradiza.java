package Plataforma;

import Fabricas.Ropero;
import Juego.Colisionador;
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
