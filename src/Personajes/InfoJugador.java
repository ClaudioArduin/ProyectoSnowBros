package Personajes;

import Juego.ModoDeJuego;

public class InfoJugador {
	
	protected ModoDeJuego modo;
	protected int vidas, puntaje;
	
	public InfoJugador() {
		vidas=3;
		puntaje=0;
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
	
	public int getPuntaje() { return puntaje; }
	
	public void setModoJuego(ModoDeJuego m) {
		modo=m;
	}
}
