package Grafica;

import Juego.ModoDeJuego;

public interface ControladorJuego {

	public void iniciarPartida();
	public void setDominio(int dominio);
	public void setMoviendoDerecha(boolean b);
	public void setMoviendoIzquierda(boolean b);
	public void setSaltando(Boolean b);
	public void setModoJuego(ModoDeJuego modo);
	public void disparar();
}
