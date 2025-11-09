package Personajes;

import Estrategias.EstadoBasico;
import Fabricas.Ropero;

public abstract class Jefe extends Enemigo{

	public Jefe(int x, int y, int alto, int velocidadInicial, int ancho, Ropero ropero, EstadoBasico estrategia) {
		super(x, y, alto, ancho, ancho, ropero, estrategia);
		// TODO Auto-generated constructor stub
	}
}