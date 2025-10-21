package Juego;

import Fabricas.Ropero;
import Grafica.ControladorJuego;
import Grafica.Observer;

public interface ElementoLogico {
	public Ropero getRopero();
	public int getX();
	public int getY();
	public int getAncho();
	public int getAlto();
	public void registrarObserver(Observer observer);
	
	
	
}
 