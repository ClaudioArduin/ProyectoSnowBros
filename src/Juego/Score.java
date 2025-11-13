package Juego;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Score implements Serializable  {

	protected int puntaje;
	protected String nombreJugador;

	
	public Score(int p, String nombre) {
		puntaje=p;
		nombreJugador=nombre;
	}
	
	public int getPuntaje() {return puntaje;}
	public String getNombreJugador() {return nombreJugador;}
	public void setPuntaje(int p) {puntaje=p;};
	public void setNombreJugador(String nombre) { nombreJugador = nombre;}
	
	public String toString() {
		return nombreJugador + "        " + puntaje + "       puntos";
	}
}