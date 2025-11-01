package Juego;


import java.util.LinkedList;

import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.ControladorJuego;
import PowerUps.GeneradorRandomPowerUp;
import Proyectil.*;

public class Juego implements ControladorJuego{
	
	protected Ranking [] misRanking;
	protected ModoDeJuego modoActual;
	protected Nivel nivelActual;
	protected GeneradorDeNivel generador;
	protected ControladorGrafica controladorGrafica;
	protected FabricaElementosJuego miFabrica;
	
	public Juego() {
		misRanking = new Ranking [5];
		generador = new GeneradorDeNivel();	
	}
	
	public void iniciarPartida() {
		nivelActual = generador.generarNivel1(miFabrica, this);
		registrarBro();
		nivelActual.iniciarHilos();
		controladorGrafica.mostrarPanelNivel();
		nivelActual.setModoJuego(modoActual);
		modoActual.setJuego(this);
	}
	
	public void registrarBro() {
		controladorGrafica.registrarElemento(nivelActual.getBro());
	}
	
	public void registrarElemento(ElementoJuego elem){
		controladorGrafica.registrarElemento(elem);
	}

	public void repintarPanel() {
		controladorGrafica.repintarPanel();
	} 
	
	public Nivel getNivel() {
		return nivelActual;
	}
	
	public void setControladorGrafica(ControladorGrafica cg) {
        this.controladorGrafica = cg;
	}
	
	public void setDominio(int dominio){
		if(dominio == 1){
			miFabrica = new FabricaElementosJuego(new RoperoOriginal());
			}
		else{
			miFabrica = new FabricaElementosJuego(new RoperoAlternativo());
		}
	}
	
	public void setModoJuego(ModoDeJuego modo) {
		modoActual=modo;
		
	}

	public void setMoviendoDerecha(boolean b) {
		nivelActual.moverDerecha(b);
		
	}
	
	public void setMoviendoIzquierda(boolean b) {
		nivelActual.moverIzquierda(b);
		
	}

	public void setSaltando(Boolean b) {
		nivelActual.saltar(b); 
		
	}

	public void setVida(int v) {
		controladorGrafica.setVida(v);
	}
	
	public void setPuntaje(int p) {
		controladorGrafica.setPuntaje(p);
	}
	 
	public void setVelocidad(int v) {
		controladorGrafica.setVelocidad(v);
	}
	
	public void eliminarme(ElementoJuego elemento) {
		controladorGrafica.eliminarme(elemento);
	}

	public void perder() {
		nivelActual.pararHilo();
		controladorGrafica.mostrarPanelGameOver();
	}

	@Override
	public void disparar() {
		DisparoNieve disparo = miFabrica.crearDisparoNieve(nivelActual.getBro().getX(), nivelActual.getBro().getY(), nivelActual.getBro().getDireccion());
		nivelActual.agregarMovible(disparo);
		disparo.setJuego(this);
		disparo.setNivel(nivelActual);
		nivelActual.disparaBro(disparo);
		controladorGrafica.registrarElemento(disparo);
	}
	
	public void generarPowerUpRandom() {
		new GeneradorRandomPowerUp(this, nivelActual, miFabrica);
	}
}
