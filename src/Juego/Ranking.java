package Juego;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.LinkedList;

public class Ranking implements Serializable {
	
	protected LinkedList<Score> ranking;
	
	public Ranking() {
		ranking = new LinkedList<Score>();
	}
	
	public boolean agregarPuntaje(String n, int puntaje ) {
		Score nuevoScore = new Score(puntaje, n);
		ranking.add(nuevoScore);
		ordenarRanking(ranking);
		if (ranking.size() > 5) {
		    ranking.removeLast();
		}
		return ranking.contains(nuevoScore);
	}	

	public void ordenarRanking(LinkedList<Score> ranking) {
			boolean huboIntercambio;
			int n = ranking.size();
			
			for (int i = 0; i < n - 1; i++) {
				huboIntercambio = false;
				for (int j = 0; j < n - i - 1; j++) {
					Score actual = ranking.get(j);
					Score siguiente = ranking.get(j + 1);
					if (siguiente.getPuntaje() > actual.getPuntaje()) {
						ranking.set(j, siguiente);
						ranking.set(j + 1, actual);
						huboIntercambio = true;
					}
				}
				if (!huboIntercambio) break;
		}
	}
	public  LinkedList<Score> obtenerRanking() {
		return ranking;
	}
	
	
}