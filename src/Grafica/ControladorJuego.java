package Grafica;

import Juego.ModoDeJuego;
import Juego.Nivel;

public interface ControladorJuego {
	
	public Nivel getNivel();
	public void generarNivelUno();
	public void setDominio(int dominio);
	public void setMoviendoDerecha(boolean b);
	public void setMoviendoIzquierda(boolean b);
	public void setSaltando(Boolean b);
	public void setModoJuego(ModoDeJuego modo);
	public void dispararNieve();
}
