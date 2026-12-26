package Juego;

import Fabricas.Ropero;

public interface ElementoLogico {
	public Ropero getRopero();
	public int getX();
	public int getY();
	public int getAncho();
	public int getAlto();
	default boolean esInvisible() {return true;}
}
 