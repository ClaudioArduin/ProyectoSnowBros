package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;
import Juego.Visitable;
import Juego.ElementoJuego;
import Juego.Movible;

public abstract class Personaje extends ElementoJuego implements Visitor,Visitable, Movible {
	
	protected int velocidadX, velocidadY;
	 protected boolean enSuelo;

	public Personaje(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		enSuelo=false;
		// TODO Auto-generated constructor stub
	}

    protected abstract void setEstadoVisual(int i);
	
    public int getVelocidadX() {
    	return velocidadX;
    }
    public int getVelocidadY() {
    	return velocidadY;
    }
    public boolean estaEnSuelo() {
    	return enSuelo;
    }
    
    public void setEnSuelo(boolean b) {
    	enSuelo = b;
    }
    public void setVelocidadX(int x) {
    	velocidadX=x;
    }
    public void setVelocidadY(int y) {
    	velocidadY=y;
    }
    
}