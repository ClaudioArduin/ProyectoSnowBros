package Juego;

import java.util.Iterator;
import java.util.LinkedList;

import Personajes.*;
import PowerUps.PowerUp;
import Proyectil.*;

public class Nivel {
	 
	protected Bro bro;
	protected LinkedList<ElementoJuego> elementosDeJuego; 
	protected LinkedList<Movible> misMovibles; 
	protected LinkedList<Enemigo> misEnemigos;
	protected LinkedList<PowerUp> misPowerUps;
	protected LinkedList<ElementoJuego> paraEliminar;
	protected LinkedList<Movible> moviblesPendientes;
	protected LinkedList<ElementoJuego> elementosPendientes;
	protected LinkedList<Enemigo> enemigosPendientes;
	protected LinkedList<PowerUp> PowerUpPendiente;
	protected HiloParaBro hiloBro;
	protected Juego miJuego;
	protected int numeroDeNivel;
	protected int cantIntangibles;
	protected int tiempoHastaCalabaza;
	public boolean deboGenerarJefe;
	
	public Nivel(Juego j) {
		miJuego = j;
		elementosDeJuego = new LinkedList<ElementoJuego>();
		misMovibles = new LinkedList<Movible>();
		misEnemigos = new LinkedList<Enemigo>();
		misPowerUps = new LinkedList<PowerUp>();
		moviblesPendientes = new LinkedList<Movible>();
		paraEliminar = new LinkedList<ElementoJuego>();
		PowerUpPendiente = new LinkedList<>();
		enemigosPendientes = new LinkedList<>();
		elementosPendientes = new LinkedList<>();
		hiloBro = new HiloParaBro();
		tiempoHastaCalabaza=1000;
		cantIntangibles=0;
		deboGenerarJefe=true;
	}
	
	public void repintarPanel() { 
		miJuego.repintarPanel();
	}
	
	public void iniciarHilos() {
		hiloBro.agregar(this);
		hiloBro.start();
	}
	

	public void pararHilo() {
		hiloBro.parar();
	}
	
	public void generarPowerUpRandom() {
		miJuego.generarPowerUpRandom();
	}
	
	public void agregarEnemigo(Enemigo e) {
		enemigosPendientes.addLast(e);
	}

	public void agregarElemento(ElementoJuego e) {
		elementosDeJuego.addLast(e);
		miJuego.registrarElemento(e);	
	}
	
	public void agregarPowerUp(PowerUp p) {
		PowerUpPendiente.addLast(p);
	}

	public void agregarMovible(Movible m) {
		moviblesPendientes.add(m);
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
	public void eliminarPendientes() {
		for (ElementoJuego e : paraEliminar) {
            elementosDeJuego.remove(e);
            misMovibles.remove(e);
            misEnemigos.remove(e);
            misPowerUps.remove(e);
            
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
	
	public Bro getBro() {
		return bro;
	}
	
	public int getNumeroDeNivel() {
		return numeroDeNivel;	
	}
	
	public LinkedList<Movible> getPendientes(){
		return moviblesPendientes;
	}
	
	public int getPuntaje() {
		return bro.getPuntaje();
	}
	
	public ModoDeJuego getModoDeJuego() {
		return miJuego.getModoJuego();
	}
	
	public void verificarColisiones() {
        verificarColisionBro();
        verificarColisionEnemigo();
	}
	
	public void setModoJuego(ModoDeJuego modo) {
		bro.setModoJuego(modo);
	}
	
	public ModoDeJuego setModoJuego() {
		 return miJuego.getModoJuego();
	}
	
	public void setdeboGenerarJefe(boolean b) {
		deboGenerarJefe = b;
	}
	
	public void setNumeroDeNivel(int n) {
		numeroDeNivel = n;
		
	}
	
	private void verificarColisionBro() {
	    bro.setEnSuelo(false);
	    Iterator<ElementoJuego> it = elementosDeJuego.iterator();
	    while (it.hasNext()) {
	        ElementoJuego elemento = it.next();
	        if (bro.getBounds().intersects(elemento.getBounds())) {
	            bro.aceptar(elemento);
	        }
	    }
	}

	public void verificarColisionEnemigo() {
	    Iterator<Enemigo> itEnemigos = misEnemigos.iterator();
	    while (itEnemigos.hasNext()) {
	        Enemigo e = itEnemigos.next();
	        Iterator<ElementoJuego> itElementos = elementosDeJuego.iterator();
	        while (itElementos.hasNext()) {
	            ElementoJuego elemento = itElementos.next();
	            if (e.getBounds().intersects(elemento.getBounds())) {
	                e.aceptar(elemento);
	            }
	        }
	    }
	} 
	
	public void disparaBro(DisparoNieve d) {
		bro.disparar();
	}
	
	public void actualizar(float tiempoTranscurrido) {
		bro.actualizar(tiempoTranscurrido);
		tiempoHastaCalabaza-=tiempoTranscurrido;
		for (Enemigo e : misEnemigos) {
	        e.actualizar(tiempoTranscurrido);
	    }
		int puntaje = bro.getPuntaje();
		if(!deboGenerarJefe) {
			getModoDeJuego().actualizar(tiempoTranscurrido, misEnemigos.size()-cantIntangibles, puntaje);
		}
		else if(numeroDeNivel==1 && misEnemigos.size()-cantIntangibles==0){
			miJuego.generarMoghera(500, 400);
			deboGenerarJefe=false;
		}
		else if(numeroDeNivel==2 && misEnemigos.size()-cantIntangibles==0) {
			miJuego.generarKamakichi(500, 450);
			deboGenerarJefe=false;
		}
		for (PowerUp p :misPowerUps) {
			p.actualizar(tiempoTranscurrido);
		}
		if(tiempoHastaCalabaza==0) {
			miJuego.generarCalabaza();
			tiempoHastaCalabaza=-1;
			cantIntangibles++;
		}
	}

	public void actualizarListas() {
		misEnemigos.addAll(enemigosPendientes);
		enemigosPendientes.clear();
		elementosDeJuego.addAll(elementosPendientes);
		elementosPendientes.clear();
		misMovibles.addAll(moviblesPendientes);
		moviblesPendientes.clear();
		misPowerUps.addAll(PowerUpPendiente);
		PowerUpPendiente.clear();
	}
	
	public void aumentarCantIntangibles() {
		cantIntangibles++;
	}
	
	public String getNombre() {
		return bro.getNombre();
	}

	public void setNombre(String nombre) {
		bro.setNombre(nombre);
	}

	public void setInformacionABro(InfoJugador miInfo) {
		bro.setInfoJugador(miInfo);
		
	}
}