package Plataforma;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.EstrategiaBasicaDeMovimientoLateral;
import Personajes.EstrategiaDeMovimiento;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class PlataformaEstatica  extends Plataforma  {

	public PlataformaEstatica(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	@Override
	public void visitar(Bro b) {
		if(b.getVelocidadY()>=0) b.setEnSuelo(true);
		int nuevaY = this.getY()+20 - b.getAlto();
        b.setY(nuevaY);
	}

	@Override
	public void visitar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(TrollRojo b) {

		/*EstrategiaDeMovimiento estrategiaNuevaIzquierdaDerecha = new EstrategiaBasicaDeMovimientoLateral();
		b.setEstrategiaDeMovimiento(estrategiaNuevaIzquierdaDerecha);
		b.setY(b.getY()-5); */
		b.setChocarConPlataforma();
		if(b.getDireccion()==1) {
			b.getRopero().setEstadoActual(1);
		}
		else {
			b.getRopero().setEstadoActual(2);
		}
	}

	@Override
	public void visitar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(RanaDeFuego b) {
		b.setChocarConPlataforma();
		if(b.getDireccion()==1) {
			b.getRopero().setEstadoActual(1);
		}
		else {
			b.getRopero().setEstadoActual(2);
		}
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
