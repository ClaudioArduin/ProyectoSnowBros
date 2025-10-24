package Personajes;

import Fabricas.Ropero;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class TrollAmarillo extends Enemigo implements Transformable{

	public TrollAmarillo(int x, int y, int ancho, int alto, Ropero roperoParaTrollAmarillo) {
		super(x,y,alto, ancho, roperoParaTrollAmarillo);
	}

	

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'mover'");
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
