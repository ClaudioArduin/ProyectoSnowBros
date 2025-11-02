package PowerUps;

import java.util.Timer;
import java.util.TimerTask;
import Fabricas.Ropero;
import Juego.ElementoJuego;

public abstract class PowerUp extends ElementoJuego {
	protected int puntaje=300;
	protected int tiempoEnMapa=6000;
	protected int tiempoEfecto=10000;
	protected boolean eliminado;
	public PowerUp(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);	//desaparece el power up despues de cierto tiempo
		Timer timer = new Timer(); //crea temporizador
	    timer.schedule(new TimerTask() {
	        @Override
	        // Esta es la tarea que se ejecutará cuando se cumpla el tiempo
	        public void run() {
	        	//se verifica si se agarro el power up
	            if (!eliminado) {
	            	//marca como eliminado para evitar doble eliminacion
	                eliminado = true;
	                //avisa al nivel que el elemento debe ser eliminado del mapa
	                miNivel.marcarParaEliminar(PowerUp.this);
	                //elimina el power up del juego
	                miJuego.eliminarme(PowerUp.this);
	            } 
	        }
	    }, tiempoEnMapa);
	}
	
	public int getPuntaje() {
		return puntaje;
	} 
}
