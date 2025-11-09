package Personajes;

import Juego.ModoDeJuego;

public class InfoJugador {
	
	protected String nombre;
	protected ModoDeJuego modo;
	protected int vidas, puntaje;
	
	public InfoJugador() {
		vidas=3;
		puntaje=0;
	}
	
	public void restarVida() { 
		if(vidas>1)
			vidas--; 
		else
			modo.perder();
	}
	
	public void sumarVida() { 
		vidas++; 
	}
	
	public int getVidas() { return vidas; }
	
	public int getPuntaje() { return puntaje; }
	
	public void setModoJuego(ModoDeJuego m) { modo=m;}
	public void aumentarPuntaje(int p) {
	    puntaje += p;
	}

	public void setVida(int v) {
		vidas=v;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
