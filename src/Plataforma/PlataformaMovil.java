package Plataforma;

import Fabricas.Ropero;
import Juego.Colisionador;
import Juego.Movible;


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
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

}
