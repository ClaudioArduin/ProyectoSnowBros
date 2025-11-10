package Plataforma;

import Estrategias.EstadoMoviendoLateral;
import Estrategias.EstadoBasico;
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


public class PlataformaEstatica  extends Plataforma  {

	public PlataformaEstatica(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	@Override
	public void visitar(Bro b) {
		if(b.getVelocidadY()>=0) {
			b.setEnSuelo(true);
			if(b.getEnSueloResbaladizo()) {
				b.setVelocidad(b.getVelocidad()*2);
				b.setEnSueloResbaladizo(false);
			}
		}else b.setEnSuelo(false);
	}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setChocarConPlataforma();
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setChocarConPlataforma();
	}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChocarConPlataforma();
	}
	@Override
	public void visitar(Fantasma b) {}


	@Override
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

	

}
