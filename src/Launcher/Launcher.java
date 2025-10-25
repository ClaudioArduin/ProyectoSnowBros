package Launcher;

import Grafica.GUI;
import Juego.Juego;
import Grafica.ControladorJuego;

public class Launcher {
	
	public static void main (String [] args) {
				
				// 1. Crea los objetos
				Juego miJuego = new Juego();
				GUI miGui = new GUI((ControladorJuego) miJuego); // La GUI recibe al Juego
				
		        // 2. ¡CONECTA AL REVÉS!
		        // El Juego recibe a la GUI
		        miJuego.setControladorGrafica(miGui); 
		        
		        // 3. Configura la ventana (pero aún no la muestra)
				miGui.configurarVentana();
			}
	}
