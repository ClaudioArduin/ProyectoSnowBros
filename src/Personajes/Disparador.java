package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Fabricas.Ropero;

public abstract class Disparador extends Enemigo{

	public Disparador(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategiaActual);
	}

	public abstract void disparar();
	
}
