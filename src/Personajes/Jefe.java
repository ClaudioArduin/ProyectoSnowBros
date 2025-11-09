package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Fabricas.Ropero;

public abstract class Jefe extends Enemigo{

	public Jefe(int x, int y, int alto, int velocidadInicial, int ancho, Ropero ropero, EstrategiaDeMovimiento estrategia) {
		super(x, y, alto, ancho, ancho, ropero, estrategia);
		// TODO Auto-generated constructor stub
	}
}