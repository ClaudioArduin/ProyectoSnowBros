package Juego;

import java.util.LinkedList;

import Fabricas.FabricaElementosJuego;
import Personajes.Enemigo;

public abstract class ModoDeJuego {
	protected Juego miJuego;
	protected boolean juegoActivo = true;
	
	protected Ranking rankingClasico;
	protected Ranking rankingContrareloj;
	protected Ranking rankingSupervivencia;
	
	protected FabricaElementosJuego miFabrica;
	protected Nivel miNivel;
	 
	public ModoDeJuego() {}
	
	public void perder() {
		juegoActivo = false;
		miJuego.perder();
	}
	public void ganar() {
		juegoActivo = false;
		miJuego.ganar();
	}
	public void setJuego(Juego j) {
		miJuego=j;
	}
	public void setFabrica(FabricaElementosJuego f) {
		miFabrica=f;
	}
	public void setNivel(Nivel n) {
		miNivel=n;
	}
	public void setRankings() {
		rankingClasico = miJuego.getRankingClasico();
		rankingContrareloj= miJuego.getRankingContrareloj();
		rankingSupervivencia = miJuego.getRankingSupervivencia();
	}
	public boolean getJuegoActivo() {
		return juegoActivo;
	}
	public void activarJuego() {
		juegoActivo = true;
	}
	
	public void actualizar(float tiempoTranscurrido, int cantEnemigos, int puntaje) {
        if (!juegoActivo) { return;}
        checkearGanar(cantEnemigos, puntaje);
        if (juegoActivo) {
        	this.actualizarTiempo(tiempoTranscurrido);
        }
	}
	public abstract boolean agregarAlRanking(String nombre, int puntaje);
	
	public abstract Ranking obtenerRanking();
	
	public abstract void actualizarTiempo(float tiempoTranscurrido);
	
	public abstract void checkearGanar(int cantEnemigos, int puntaje);

	public void generarEnemigo() {
		// TODO Auto-generated method stub
		
	}
	
	
}