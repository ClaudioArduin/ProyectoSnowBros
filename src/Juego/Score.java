package Juego;

import java.io.Serializable;

public class Score implements Serializable  {
	
	//atributos
	
	protected int puntaje;
	protected String nombreJugador;
	protected int tiempo;
	//constructor
	
	public Score(int p, String nombre, int t) {
		puntaje=p;
		nombreJugador=nombre;
	}
	
	//metodos
	public int getPuntaje() {return puntaje;}
	public String getNombreJugador() {return nombreJugador;}
	public void setPuntaje(int p) {puntaje=p;};
	public void setNombreJugador(String nombre) { nombreJugador = nombre;}
	
	public String toString() {
		return nombreJugador + "        " + puntaje + "       puntos";
	}
}