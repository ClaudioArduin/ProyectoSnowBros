package Grafica;

import Juego.ModoDeJuego;


public interface ControladorVistas {
	public void mostrarPanelNivel();
	public void mostrarPanelPrincipal() ;
	public void mostrarPanelPuntaje() ;
	public void mostrarPanelDominio() ;
	public void mostrarPanelModoJuego() ;
	public void mostrarPanelGameOver();
	public void setDominio(int dominio);
	public void setModoJuego(ModoDeJuego modo);
	public void iniciarJuego();
	public ControladorJuego getControlador();
	public void configuracionPanelNivel();
	void mostrarPanelGanar(boolean b);
	public void limpiarPanelNivel();
	public void desactivarJefes();
	public void setContrareloj();
	
}