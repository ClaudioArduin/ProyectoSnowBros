package Juego;


import java.util.LinkedList;

import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.ControladorJuego;
import Grafica.Observer;
import Grafica.ObserverGrafico;
import Personajes.Bro;
import Personajes.Enemigo;

public class Juego implements ControladorJuego{
	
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
	
	
	public void registrarObservers() {
		LinkedList<ElementoJuego> elementosDeJuego; 
		elementosDeJuego=nivelActual.getElementosJuego();
		for(ElementoJuego elem:elementosDeJuego) {
			controladorGrafica.registrarElemento(elem);
		}
		controladorGrafica.registrarElemento(nivelActual.getBro());
		
	}

	
	public void setMoviendoDerecha(boolean b) {
		nivelActual.moverDerecha(b);
		
	}


	public void setMoviendoIzquierda(boolean b) {
		nivelActual.moverIzquierda(b);
		
	}

	@Override
	public Nivel getNivel() {
		return nivelActual;
	}

<<<<<<< HEAD
	public void setSaltando(Boolean b) {
		nivelActual.saltar(b); 
		
	}

}
=======
	public void setVida(int v) {
		controladorGrafica.setVida(v);
	}
	
	public void setPuntaje(int p) {
		controladorGrafica.setPuntaje(p);
	}
	
	public void setVelocidad(int v) {
		controladorGrafica.setVelocidad(v);
	}
} 
>>>>>>> branch 'Recursos' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
