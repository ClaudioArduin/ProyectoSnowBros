package Juego;

import java.util.LinkedList;

import Personajes.*;

public class Nivel {
	
	protected Bro bro;
	protected LinkedList<ElementoJuego> elementosDeJuego; 
	protected LinkedList<Movible> misMovibles; 
	protected LinkedList<Enemigo> misEnemigos; 
	protected Thread hiloBro;
	
	public Nivel() {
		elementosDeJuego = new LinkedList<ElementoJuego>();
		misMovibles = new LinkedList<Movible>();
		misEnemigos = new LinkedList<Enemigo>();
		 
	}
	public void agregarHiloBro() {
		hiloBro = new HiloParaBro(bro);
		hiloBro.start();
	}
	
	public void agregarEnemigo(Enemigo e) {
		misEnemigos.addLast(e);
		elementosDeJuego.addLast(e);
		misMovibles.addLast(e);
	}

	public void agregarElemento(ElementoJuego e) {
		elementosDeJuego.addLast(e);
		
	}
	public void agregarMovible(Movible m) {
		misMovibles.addLast(m);
		elementosDeJuego.addLast((ElementoJuego) m);
	}
	
	public void agregarBro(Bro b) {
		bro = b;	
	}

	public Bro getBro() {
		return bro;
	}
	
	public void moverAbajo(boolean b) {
		bro.moverAbajo(b);
	}
	public void moverArriba(boolean b) {
		bro.moverArriba(b);
	}
	public void moverIzquierda(boolean b) {
		bro.moverIzquierda(b);
	}
	public void moverDerecha(boolean b) {
		bro.moverDerecha(b);
	}
	
	public LinkedList<ElementoJuego> getElementosJuego(){
		return elementosDeJuego;
	}
	public LinkedList<Movible> getMisMovibles(){
		return misMovibles;
	}
	public LinkedList<Enemigo> getMisEnemigos(){
		return misEnemigos;
	}
	
}
