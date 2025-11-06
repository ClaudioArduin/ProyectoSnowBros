package Launcher;

import Grafica.GUI;
import Juego.Juego;
import Grafica.ControladorJuego;

public class Launcher {
	public static void main (String [] args) {
		Juego miJuego = new Juego();
		GUI miGui = new GUI((ControladorJuego) miJuego);
        miJuego.setControladorGrafica(miGui); 
		miGui.configurarVentana();
	}
}