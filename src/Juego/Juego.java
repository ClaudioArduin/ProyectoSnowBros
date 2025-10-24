package Juego;


import java.util.LinkedList;

import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.Observer;
import Grafica.ObserverGrafico;
import Personajes.Bro;
import Personajes.Enemigo;

public class Juego implements ControladorJuego, Grafica.ControladorJuego{
	
	protected Ranking [] misRanking;
	protected ModoDeJuego modoActual;
	protected Nivel nivelActual;
	protected GeneradorDeNivel generador;
	protected ControladorGrafica controladorGrafica;
	protected FabricaElementosJuego miFabrica;
	
	public Juego() {
		
	}
	
	public void setControladorGrafica(ControladorGrafica cg) {
        this.controladorGrafica = cg;
	}
	
	
	public void iniciarPartida() {
		generador = new GeneradorDeNivel();
		nivelActual = generador.generarNivel1(miFabrica);
		registrarObservers();
		nivelActual.iniciarHilos();
		controladorGrafica.mostrarPanelNivel();
	}
	
	public void controlarMovimientoBro(String direccion) {
		   
	}
	public void setDominio(int dominio){
		if(dominio == 1){
			miFabrica = new FabricaElementosJuego(new RoperoOriginal());
			}
		else{
			miFabrica = new FabricaElementosJuego(new RoperoAlternativo());
		}
		
	}
	@Override
	public void controlarMovimiento() {
		// TODO Auto-generated method stub
		
	}
	
	public void registrarObservers() {
		LinkedList<ElementoJuego> elementosDeJuego; 
		elementosDeJuego=nivelActual.getElementosJuego();
		for(ElementoJuego elem:elementosDeJuego) {
			Observer observerElem=controladorGrafica.registrarElemento(elem);
		}
		Observer observerJugador = controladorGrafica.registrarElemento(nivelActual.getBro());
		
	}

	@Override
	public void setMoviendoArriba(boolean b) {
		nivelActual.moverArriba(b);
		
	}

	@Override
	public void setMoviendoAbajo(boolean b) {
		nivelActual.moverAbajo(b);
		
	}

	@Override
	public void setMoviendoDerecha(boolean b) {
		nivelActual.moverDerecha(b);
		
	}

	@Override
	public void setMoviendoIzquierda(boolean b) {
		nivelActual.moverIzquierda(b);
		
	}
	
	
}

	


