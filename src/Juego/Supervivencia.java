package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Random;

import Personajes.Enemigo;

public class Supervivencia extends ModoDeJuego {
	protected float tiempoAcumulado;
	protected int segEntreAparicion;
	protected Random random;
	protected int puntajeParaGanar=3000;
	public Supervivencia() {
		tiempoAcumulado=0;
		segEntreAparicion=3;
		random= new Random();
	}
	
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
		
<<<<<<< HEAD
		if (puntaje >= 3000) {
			if(miNivel.getNumeroDeNivel() == 1) {
				miJuego.generarNivelDos();
			}else {
				ganar();
			}
=======
		if (puntaje >= puntajeParaGanar) {
			ganar();
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		}
	}
	
	//@Override
	//public void actualizar(float tiempoTranscurrido, int cantEnemigos, int puntaje) {}

	@Override
	public void actualizarTiempo(float tiempoTranscurrido) {
		tiempoAcumulado+=tiempoTranscurrido;
		if(tiempoAcumulado>=segEntreAparicion) {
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