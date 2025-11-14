package Personajes;

import Estrategias.EstadoBasico;
import Fabricas.Ropero;

public abstract class Jefe extends Enemigo{
	
	int vida;
	
	public Jefe(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstadoBasico estrategia, int v) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategia);
		vida = v;
	}
	
	public abstract void disparar();
	
	public void disminuirVida() {vida--;}  
	
	public int getVida() {return vida;}
	public EstadoBasico getEstadoActual(){
		return estadoActual;
	}
}