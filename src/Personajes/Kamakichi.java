package Personajes;

import Fabricas.Ropero;
import Juego.Colisionador;
import Plataforma.Plataforma;

public class Kamakichi extends Jefe{

	public Kamakichi(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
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
