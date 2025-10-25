package Proyectil;

import Fabricas.Ropero;

public class DisparoFuego extends Proyectil{
	
	public DisparoFuego(int x, int y, int ancho, int alto, Ropero ropero) {
		super(x, y, ancho, alto, ropero);
	}

	@Override
	public void mover() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void notificarObserver() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
	}

}
