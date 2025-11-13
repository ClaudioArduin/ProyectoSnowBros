package Plataforma;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class PlataformaQuebradiza extends Plataforma {

	public PlataformaQuebradiza(int x, int y, int ancho, int alto, Ropero roperoParaQuebradiza) {
		super(x,y,alto,ancho,roperoParaQuebradiza);
	}

	@Override
	public void visitar(Bro b) {
		if(b.getVelocidadY()>=0) {
			b.setEnSuelo(true);
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
		}
	}
	@Override
	public void visitar(TrollAmarillo b) {b.setChocarConPlataforma();}
	@Override
	public void visitar(TrollRojo b) {b.setChocarConPlataforma();}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {b.setChocarConPlataforma();}
	@Override
	public void visitar(Fantasma b) {}

	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}

}
