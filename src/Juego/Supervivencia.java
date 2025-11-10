package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;
import java.util.Random;

import Fabricas.FabricaElementosJuego;
import Personajes.Enemigo;

public class Supervivencia extends ModoDeJuego {
	protected float tiempoAcumulado;
	protected int segEntreAparicion;
	protected int oleadaActual = 1;
	protected Random random;
	public Supervivencia() {
		tiempoAcumulado=0;
		segEntreAparicion=3;
		random= new Random();
		
	}
	/*public void generarOleada() {
	    for (int i = 0; i < oleadaActual + 2; i++) {
	        generarEnemigo(); // reutilizás tu método actual
	    }
	    oleadaActual++;
	}*/
	@Override
	public void generarEnemigo() {
	    Enemigo nuevo = generarEnemigoRandom();
	    miNivel.agregarEnemigo(nuevo);
	    miNivel.agregarElemento(nuevo);
	    miNivel.agregarMovible(nuevo);
        nuevo.setNivel(miNivel);
        nuevo.setJuego(miJuego);
		
	}
	public Enemigo generarEnemigoRandom() {
		int tipo= random.nextInt(3);
		switch (tipo){
			case 0: return miFabrica.crearTrollRojo(100, 200);
			case 1: return miFabrica.crearTrollAmarillo(500, 300);
			case 2: return miFabrica.crearRanaDeFuego(400, 100);
			default: return miFabrica.crearTrollRojo(100, 200);
		}
	}
	
	@Override
	public void checkearGanar(int cantEnemigos, int puntaje) {
		
		if (puntaje >= 3000) {
			ganar();
		}
	}
	
	//@Override
	//public void actualizar(float tiempoTranscurrido, int cantEnemigos, int puntaje) {}

	@Override
	//sirve para que controlar apariciones de enemigos
	public void actualizarTiempo(float tiempoTranscurrido) {
		System.out.println("actualizarTiempo llamado con: " + tiempoTranscurrido);
		tiempoAcumulado+=tiempoTranscurrido;
		if(tiempoAcumulado>=segEntreAparicion) {
			System.out.println("Generando enemigo...");
			generarEnemigo();
			tiempoAcumulado=0;
		}
	}
	
	public boolean agregarAlRanking(String nombre, int puntaje) {
		return rankingSupervivencia.agregarPuntaje(nombre, puntaje);	
	}
	

	@Override
	public Ranking obtenerRanking() {
		return rankingSupervivencia;
	}
	
	public Ranking leerArchivoRanking() {
		try {
			FileInputStream archivoALeer = new FileInputStream("ranking_supervivencia.txt");
			ObjectInputStream objetoALeer = new ObjectInputStream(archivoALeer);
			rankingSupervivencia = (Ranking) objetoALeer.readObject();
		} 
		catch (FileNotFoundException e) {}
		catch(IOException e){
			e.printStackTrace();
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return rankingSupervivencia;
	}
	

}