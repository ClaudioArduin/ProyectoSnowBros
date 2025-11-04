package Grafica;

import Juego.ElementoJuego;
import Juego.ElementoLogico;

public interface ControladorGrafica {
	
	public void registrarControladorJuego();
	public void mostrarPanelPrincipal();
	public void mostrarPanelPuntaje();
	public void mostrarPanelNivel();
	public void mostrarPanelDominio();
	public void mostrarPanelModoJuego();
	public void mostrarPanelGameOver();
	public void mostrarPanelGanar();
	public void registrarElemento(ElementoLogico elementoLogico);
	public void limpiarPanelNivel();
	public void eliminarme(ElementoJuego elemento);
	public void setVida(int v);
	public void setPuntaje(int p);
	public void setVelocidad(int v);
	public void repintarPanel();
	
}
