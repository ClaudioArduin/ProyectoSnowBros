package Grafica;

import Juego.ModoDeJuego;
import Juego.Nivel;
import Juego.Ranking;

public interface ControladorJuego {
	
	public Nivel getNivel();
	public void generarNivelUno();
	public void setDominio(int dominio);
	public void setMoviendoDerecha(boolean b);
	public void setMoviendoIzquierda(boolean b);
	public void setSaltando(Boolean b);
	public void setModoJuego(ModoDeJuego modo);
	public ModoDeJuego getModoJuego();
	public void dispararNieve();
	public Ranking getRankingClasico();
	public Ranking getRankingContrareloj();
	public Ranking getRankingSupervivencia();
	public void setNombre(String nombre);
	public void desactivarJefes();
}