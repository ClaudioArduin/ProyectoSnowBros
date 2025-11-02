package Personajes;

import java.util.Timer;
import java.util.TimerTask;

import Fabricas.Ropero;

public abstract class Enemigo extends Personaje{
	protected EstrategiaDeMovimiento estrategiaOriginal;
	protected EstrategiaDeMovimiento estrategiaActual;
	public Enemigo(int x, int y, int alto, int ancho, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		this.estrategiaActual=estrategiaActual;
		
	}
	public void setEstrategiaDeMovimiento(EstrategiaDeMovimiento estrategia) {
		this.estrategiaActual = estrategia;
	}
	public void detenerTemporalmente(int milisegundos) {
	    estrategiaOriginal = estrategiaActual;
	    setEstrategiaDeMovimiento(new EstrategiaDetenida());
	    Timer timer = new Timer();
	    timer.schedule(new TimerTask() {
	        @Override
	        public void run() {
	            setEstrategiaDeMovimiento(estrategiaOriginal);
	        }
	    }, milisegundos);
	}
}
