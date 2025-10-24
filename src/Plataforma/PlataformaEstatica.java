package Plataforma;

import Fabricas.Ropero;
import Juego.Colisionador;
import Personajes.Bro;


public class PlataformaEstatica  extends Plataforma implements Colisionador {

	public PlataformaEstatica(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}

	@Override 
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

	@Override
	public void chocar(Bro bro) {
		bro.noCaer();
	}

	@Override
	public void chocar(Plataforma plataforma) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'chocar'");
	}


}
