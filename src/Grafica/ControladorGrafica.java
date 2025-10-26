package Grafica;

import Juego.ElementoJuego;
import Juego.ElementoLogico;
import Juego.Nivel;

public interface ControladorGrafica {
	
	public void registrarControladorJuego();
	public void mostrarPanelPrincipal();
	public void mostrarPanelPuntaje();
	public void mostrarPanelNivel();
	public void mostrarPanelDominio();
	public void mostrarPanelModoJuego();
	public void mostrarPanelGameOver();
	public Observer registrarElemento(ElementoLogico elementoLogico);
	public void eliminarme(ElementoJuego elemento);

	public void setVida(int v);
	
	public void setPuntaje(int p);
	
	public void setVelocidad(int v);
	
}
