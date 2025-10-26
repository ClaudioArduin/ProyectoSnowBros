package Juego;

import java.util.Iterator;
import java.util.LinkedList;

import Personajes.*;
import Plataforma.PlataformaMovil;
import java.awt.Rectangle;
public class Nivel {
	 
	protected Bro bro;
	protected LinkedList<ElementoJuego> elementosDeJuego; 
	protected LinkedList<Movible> misMovibles; 
	protected LinkedList<Enemigo> misEnemigos;
	protected LinkedList<ElementoJuego> paraEliminar;
	protected HiloParaBro hiloBro;
	protected HiloPlataformaMovil hiloPlataformas;
	protected HiloMovibles hiloMovibles;
	
	public Nivel() {
		elementosDeJuego = new LinkedList<ElementoJuego>();
		misMovibles = new LinkedList<Movible>();
		misEnemigos = new LinkedList<Enemigo>();
		paraEliminar = new LinkedList<ElementoJuego>();
		hiloBro = new HiloParaBro();
		hiloPlataformas = new HiloPlataformaMovil();
		hiloMovibles = new HiloMovibles();
		 
	}
	
	public void iniciarHilos() {
		hiloBro.agregar(this);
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
	
	public void eliminarElemento(ElementoJuego e) {
		elementosDeJuego.remove(e);
		hiloBro.eliminarElemento(e);
	}
	public void eliminarMovible(Movible m) {
		misMovibles.remove(m);
		elementosDeJuego.remove(m);
		hiloBro.eliminarElemento((ElementoJuego) m);
		hiloBro.eliminarMovible(m);
	}
	public void eliminarEnemigo(Enemigo m) {
		misMovibles.remove(m);
		elementosDeJuego.remove(m);
		misEnemigos.remove(m);
		hiloBro.eliminarElemento((ElementoJuego) m);
		hiloBro.eliminarMovible(m);
	}
	
	public void eliminarPendientes() {
		for (ElementoJuego e : paraEliminar) {
            elementosDeJuego.remove(e);
            misMovibles.remove(e);
            misEnemigos.remove(e);
        }
        paraEliminar.clear();
	}
	
	 public void marcarParaEliminar(ElementoJuego e) {
	        if (!paraEliminar.contains(e)) {
	            paraEliminar.add(e);
	        }
	    }
	
	public void agregarBro(Bro b) {
		bro = b;	
	}

	public Bro getBro() {
		return bro;
	}
	public void moverIzquierda(boolean b) {
		bro.moverIzquierda(b);
	}
	public void moverDerecha(boolean b) {
		bro.moverDerecha(b);
	}
	public void saltar(Boolean b) {
		bro.saltar(b);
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
        verificarColisionBro();
        verificarColisionEnemigo();
	}
	
	public void setModoJuego(ModoDeJuego modo) {
		bro.setModoJuego(modo);
	}
	
	private void verificarColisionBro() {
	    boolean estaSobrePlataforma = false;
	    Iterator<ElementoJuego> it = elementosDeJuego.iterator();
	    while (it.hasNext()) {
	        ElementoJuego elemento = it.next();
	        if (bro.getBounds().intersects(elemento.getBounds())) {
	            bro.chocar(elemento);
	            estaSobrePlataforma = true;
	        }
	    }
	    bro.setEnSuelo(estaSobrePlataforma);
	}

	public void verificarColisionEnemigo() {
	    Iterator<Enemigo> itEnemigos = misEnemigos.iterator();
	    while (itEnemigos.hasNext()) {
	        Enemigo e = itEnemigos.next();
	        Rectangle boundsEnemigo = e.getBounds();
	        Iterator<ElementoJuego> itElementos = elementosDeJuego.iterator();
	        while (itElementos.hasNext()) {
	            ElementoJuego elemento = itElementos.next();
	            if (boundsEnemigo.intersects(elemento.getBounds())) {
	                e.chocar(elemento);
	            }
	        }
	    }
	}
	
}
