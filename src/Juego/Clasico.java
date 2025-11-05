package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;
import Personajes.Enemigo;

public class Clasico extends ModoDeJuego {
	
	public Clasico() {}

	@Override
	public void checkearGanar(LinkedList<Enemigo> l, int puntaje) {
		if (l.isEmpty()) {
			ganar();
		}
	}

	@Override
	public void actualizarTiempo(float tiempoTranscurrido) {}

	@Override
	public boolean agregarAlRanking(String nombre, int puntaje) {
		return rankingClasico.agregarPuntaje(nombre, puntaje);
		
	}

	@Override
	public Ranking obtenerRanking() {
		return rankingClasico;
	}
	public Ranking leerArchivoRanking() {
		try {
			FileInputStream archivoALeer = new FileInputStream("ranking_clasico");
			ObjectInputStream objetoALeer = new ObjectInputStream(archivoALeer);
			rankingClasico = (Ranking) objetoALeer.readObject();
		} 
		catch (FileNotFoundException e) {}
		catch(IOException e){
			e.printStackTrace();
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return rankingClasico;
	}
	

	
}