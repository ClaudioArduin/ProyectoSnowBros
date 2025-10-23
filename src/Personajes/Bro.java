package Personajes;


import java.util.LinkedList;

import javax.swing.ImageIcon;

import Fabricas.Ropero;
import Juego.Movible;

public class Bro extends Personaje{
	protected int puntaje, vidas, velocidadX, velocidadY;
	protected LinkedList<Efecto> efectos;
	protected InfoJugador miInformacion;
	protected boolean movimientoDerecha;
	protected boolean movimientoIzquierda;
	protected boolean movimientoArriba;
	protected boolean movimientoAbajo;
	
	public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x,y,alto,ancho,ropero);
		this.puntaje = 0;// como asocio esto con info jugador
		this.vidas = 0;
		velocidadX = 5;
		velocidadY = 5;// como asocio esto con info jugador
	
	} 

	@Override
	public void afectar(Personaje p) {
		// TODO Auto-generated method stub
		
	}

	public void moverDerecha(boolean b) {
		movimientoDerecha = b;
	}

	public void moverIzquierda(boolean b) {
		movimientoIzquierda = b;
	}
	
	public void moverArriba(boolean b) {
		movimientoArriba = b;
	}
	
	public void moverAbajo(boolean b) {
		movimientoAbajo = b;
	}

	public void mover() {
		if (movimientoArriba) y -= velocidadY;
	    if (movimientoAbajo) y += velocidadY;
	    if (movimientoIzquierda) x -= velocidadX;
	    if (movimientoDerecha) x += velocidadX;

	    // Opcional: límites de la pantalla
	    if (x < 0) x = 0;
	    if (y < 0) y = 0;
	    if (x + ancho > 8000) x = 8000 - ancho;
	    if (y + alto > 8000) y = 8000 - alto;
		
	} 
	
	
	
}
