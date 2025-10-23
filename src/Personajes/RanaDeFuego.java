package Personajes;

import Fabricas.Ropero;

public class RanaDeFuego extends Enemigo implements Transformable{

	public RanaDeFuego(int x, int y, int ancho, int alto, Ropero roperoParaRanaDeFuego) {
		super(x, y, alto, ancho, roperoParaRanaDeFuego);
	}

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

}
