package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;
import Personajes.Enemigo;

public class Contrareloj extends ModoDeJuego{
	  
	private float tiempoRestante = 30f;
	protected boolean yaGenere = false;
	
	@Override
	public void checkearGanar(int cantEnemigos, int puntaje) {
		if (cantEnemigos==0 && tiempoRestante<29 && tiempoRestante>0){
			ganar();
		}
	}

	public void actualizarTiempo(float tiempoTranscurrido) {
        tiempoRestante -= tiempoTranscurrido;

        if(tiempoRestante<15 && !yaGenere) {
        	miJuego.generarJefe();
        	yaGenere= true;
        }
        if (tiempoRestante <= 0) { 
        	perder();
        }
    }
	public boolean agregarAlRanking(String nombre, int puntaje) {
		return rankingContrareloj.agregarPuntaje(nombre, puntaje);
		
	}

	@Override
	public Ranking obtenerRanking() {
		return rankingContrareloj;
	}

	public Ranking leerArchivoRanking() {
		try {
			FileInputStream archivoALeer = new FileInputStream("ranking_contrareloj");
			ObjectInputStream objetoALeer = new ObjectInputStream(archivoALeer);
			rankingContrareloj = (Ranking) objetoALeer.readObject();
		} 
		catch (FileNotFoundException e) {}
		catch(IOException e){
			e.printStackTrace();
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return rankingContrareloj;
	}
	
	public void reiniciarTiempo() {
		tiempoRestante = 30f;
	}
	
	
}