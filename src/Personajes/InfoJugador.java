package Personajes;

import Juego.ModoDeJuego;

public class InfoJugador {
	
	protected ModoDeJuego modo;
	protected int vidas;
	
	public InfoJugador() {
		vidas=100;
	}
	
	public void restarVida() { 
		if(vidas>0)
			vidas--; 
		else
			modo.perder();
	}
	
	public void sumarVida() { 
		vidas++; 
	}
	
	public int getVidas() { return vidas; }
}
