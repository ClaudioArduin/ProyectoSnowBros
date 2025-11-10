package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;

import Fabricas.FabricaElementosJuego;
import Personajes.Enemigo;

public class Supervivencia extends ModoDeJuego {
	protected float tiempoAcumulado;
	protected float segEntreAparicion;
	protected FabricaElementosJuego miFabrica;
	protected Nivel miNivel;
	public Supervivencia() {
		tiempoAcumulado=0;
		segEntreAparicion=3.0f;
		
	}
	@Override
	public void generarEnemigo() {
		int tipo = (int)(Math.random() * 5); // suponiendo 5 tipos
	    Enemigo nuevo = switch (tipo) {
	        case 0 -> miFabrica.crearTrollRojo(100, 100);
	        case 1 -> miFabrica.crearTrollAmarillo(200, 100);
	        case 2 -> miFabrica.crearRanaDeFuego(150, 120);
	        case 3 -> miFabrica.crearCalabaza(180, 90);
	        case 4 -> miFabrica.crearFantasma(220, 110);
	        default -> null;
	    };

	    if (nuevo != null)
	        miNivel.agregarEnemigo(nuevo);
	}
	@Override
	public void checkearGanar(int cantEnemigos, int puntaje) {
		
		if (puntaje >= 3000) {
			ganar();
		}
	}
	
	@Override
	public void actualizar(float tiempoTranscurrido, int cantEnemigos, int puntaje) {}

	@Override
	//sirve para que controlar apariciones de enemigos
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