package Grafica;

import Juego.ElementoJuego;
import Juego.ElementoLogico;
import Juego.ModoDeJuego;

public interface ControladorGrafica {
	
	public void registrarControladorJuego();
	public void mostrarPanelPrincipal();
	public void mostrarPanelPuntaje();
	public void mostrarPanelNivel();
	public void mostrarPanelDominio();
	public void mostrarPanelModoJuego();
	public void mostrarPanelGameOver();
	public void mostrarPanelGanar(boolean b);
	public void registrarElemento(ElementoLogico elementoLogico);
	public void limpiarPanelNivel();
	public void eliminarme(ElementoJuego elemento);
	public void setVida(int v);
	public void setPuntaje(int p);
	public void setVelocidad(int v);
	public ModoDeJuego getModoJuego();
	public void repintarPanel();
	
}