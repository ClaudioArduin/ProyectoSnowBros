package Juego;

import java.util.LinkedList;

import Personajes.*;
import Plataforma.PlataformaMovil;
import java.awt.Rectangle;
public class Nivel {
	
	protected Bro bro;
	protected LinkedList<ElementoJuego> elementosDeJuego; 
	protected LinkedList<Movible> misMovibles; 
	protected LinkedList<Enemigo> misEnemigos; 
	protected LinkedList<ElementoJuego> misEstaticos ;
	protected HiloParaBro hiloBro;
	protected HiloPlataformaMovil hiloPlataformas;
	protected HiloMovibles hiloMovibles;
	
	public Nivel() {
		elementosDeJuego = new LinkedList<ElementoJuego>();
		misMovibles = new LinkedList<Movible>();
		misEnemigos = new LinkedList<Enemigo>();
		misEstaticos = new LinkedList<ElementoJuego>();
		hiloBro = new HiloParaBro();
		hiloPlataformas = new HiloPlataformaMovil();
		hiloMovibles = new HiloMovibles();
		 
	}
	/* COMENTO PQ CREO QUE SOLO DEBE HABER UN HILO SINO ES ASI POR LAS DUDAS DEJO LO DE SANTI 1/2
	public void agregarMovibleHilo(Movible m) {
		hiloMovibles.agregar(m);
	}
	
	public void agregarPlataformaMovilHilo(PlataformaMovil m) {
		hiloPlataformas.agregar(m);
	}
	
	public void agergarBroHilo(Bro bro) {
		hiloBro.agregar(bro);
	}
	
	public void iniciarHilos() {
		hiloBro.start();
		hiloPlataformas.start();
		hiloMovibles.start();
	}
	*/
	public void iniciarHilos() {
		hiloBro.agregar(this);
		hiloBro.start();
	}

	
	public void agregarEnemigo(Enemigo e) {
		misEnemigos.addLast(e);
		elementosDeJuego.addLast(e);
		misMovibles.addLast(e);
		misEstaticos.addLast(e);
	}

	public void agregarElemento(ElementoJuego e) {
		elementosDeJuego.addLast(e);
		
	}
	public void agregarMovible(Movible m) {
		misMovibles.addLast(m);
		elementosDeJuego.addLast((ElementoJuego) m);
	}
	public void agregarElementoEstatico(ElementoJuego e) {
		elementosDeJuego.addLast(e);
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
	public void verificarColisiones() {
        Bro bro = getBro();
        if (bro == null) return; 

        Rectangle broBounds = bro.getBounds();

        
        for (ElementoJuego estatico : elementosDeJuego) {
        if (broBounds.intersects(estatico.getBounds())) {
             
            bro.afectar((Colisionador) estatico); // el Bro es el visitado y será modificado por el visitor
        }
	}
	
}
}
