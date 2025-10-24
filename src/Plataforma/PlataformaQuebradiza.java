package Plataforma;

import Fabricas.Ropero;
import Juego.Colisionador;


public class PlataformaQuebradiza extends Plataforma {

	public PlataformaQuebradiza(int x, int y, int ancho, int alto, Ropero roperoParaQuebradiza) {
		super(x,y,alto,ancho,roperoParaQuebradiza);
	}

	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

	

}
