package Grafica;

import Juego.ElementoJuego;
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
	public void registrarElemento(ElementoJuego elementoLogico);
	public void limpiarPanelNivel();
	public void eliminarme(ElementoJuego elemento);
	public void setVida(int v);
	public void setPuntaje(int p);
	public void setVelocidad(int v);
	public void setDanio(int d);
	public ModoDeJuego getModoJuego();
	public void repintarPanel();
	public void setNumeroNivel(int i);
	public void actualizarTiempo();
	public void setContrareloj();
	
}