package Juego;

public class Score {
	//atributos
	protected int puntaje;
	protected String nombreJugador;
	//constructor
	public Score(int p, String nombre) {
		puntaje=p;
		nombreJugador=nombre;
	}
	//metodos
	public int getPuntaje() {return puntaje;}
	public String getNombreJugador() {return nombreJugador;}
	public void setPuntaje(int p) {puntaje=p;};
}
