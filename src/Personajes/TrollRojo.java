package Personajes;

import Fabricas.Ropero;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class TrollRojo extends Enemigo implements Transformable{
	int velocidad;
	public TrollRojo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		//velocidadX = 5;
	}

	

	public void mover() {
		
	}



	@Override
	public void chocar(Bro bro) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'chocar'");
	}



	@Override
	public void chocar(Plataforma plataforma) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'chocar'");
	}



	@Override
	public void afectar(Colisionador colisionador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'afectar'");
	}

}
