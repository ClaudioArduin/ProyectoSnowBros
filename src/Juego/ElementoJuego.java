package Juego;

import java.awt.Rectangle;

import Fabricas.Ropero;
import Grafica.Observer;

public abstract class ElementoJuego implements Visitor, ElementoLogico{
	 protected int x, y, alto, ancho;
	 protected Ropero miEstilo;
	 protected Observer observer; 
	 protected Nivel miNivel;
	 protected Juego miJuego;
	 protected int ultimaDireccion = 1; //1= derecha, -1= izquierdas
	 protected boolean enSuelo;
	 
	 public ElementoJuego(int x, int y, int alto, int ancho, Ropero ropero) {
		 this.x = x;
		 this.y = y;
		 this.alto = alto;
		 this.ancho = ancho;
		 miEstilo = ropero;
	 }
	  public int getX() {
		  return x;
	  }
	  public int getY() {
		  return y;
	  }
	  public int getAlto() {
		  return alto;
	  }
	  public int getAncho() {
		  return ancho;
	  }
	  public void setX(int x) {
		  this.x = x;
	  }
	  public void setY(int y) {
		  this.y = y;
	  }
	  public void setAlto(int alto) {
		  this.alto = alto;
	  }
	  public void setAncho(int ancho) {
		  this.ancho = ancho;
	  }
	  public void setNivel(Nivel nivel) {
		  miNivel = nivel;
	  }
	  public Ropero getRopero() {
		  return miEstilo;
	  } 
	  public void registrarObserver(Observer observer) {
		  this.observer = observer;
	  }
	  public void notificarObserver() {
		  observer.actualizar();
	  }
	  public Rectangle getBounds() {
	        return new Rectangle(x, y, ancho, alto);
	  }
	  public void setVida(int v) {
			miJuego.setVida(v);
	  }
	  public void setPuntaje(int p) {
			miJuego.setPuntaje(p);
	  }
	  public void setVelocidad(int v) {
			miJuego.setVelocidad(v);
	  }
	  public void setJuego(Juego j) {
			miJuego= j;
	  }
	  public Observer getObserver() {
		  return observer;
	  }
	  public int getDireccion() {
		  return ultimaDireccion;
	  }
	  public void cambiarDireccion() {
		  ultimaDireccion *= -1;
	  }
}
