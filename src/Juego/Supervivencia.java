package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;
import Personajes.Enemigo;

public class Supervivencia extends ModoDeJuego {

	@Override
	public void checkearGanar(LinkedList<Enemigo> l, int puntaje) {
		
		if (l.isEmpty() && puntaje >= 3000) {
			ganar();
		}
		
		if(l.isEmpty() && puntaje< 3000) {
			perder();
		}
	}

	@Override
	public void actualizar(float tiempoTranscurrido, LinkedList<Enemigo> l, int puntaje) {}

	@Override
	public void actualizarTiempo(float tiempoTranscurrido) {}
	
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