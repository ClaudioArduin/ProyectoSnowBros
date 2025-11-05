package Personajes;

import java.util.Timer;
import java.util.TimerTask;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaDetenida;
import Fabricas.Ropero;



public abstract class Enemigo extends Personaje{
	protected EstrategiaDeMovimiento estrategiaActual;
	protected EstrategiaDeMovimiento estrategiaOriginal;
	protected boolean eliminado;
	protected int velocidadInicial;
	public Enemigo(int x, int y, int alto, int ancho, int vI, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		this.estrategiaActual=estrategiaActual;
		velocidadY=5; //Velocidad lenta para movimiento basico
		velocidadX=vI;
		velocidadInicial=vI;
	}
	public void setEstrategiaDeMovimiento(EstrategiaDeMovimiento estrategia) {
		this.estrategiaActual = estrategia;
	}
	public void setChocarConPlataforma() {
		estrategiaActual.chocarConPlataforma(this);
	}
	public EstrategiaDeMovimiento getEstrategiaOriginal() {
		return estrategiaOriginal;
	}
	public void detenerTemporalmente(int milisegundos) {
        EstrategiaDeMovimiento estrategiaAuxiliar= estrategiaActual;
        setEstrategiaDeMovimiento(new EstrategiaDetenida());
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                setEstrategiaDeMovimiento(estrategiaAuxiliar);
            }
        }, milisegundos);
    }
		
	public void eliminarme(){
		
		eliminado = true;
		//avisa al nivel que el elemento debe ser eliminado del mapa
		miNivel.marcarParaEliminar(this);
		//elimina el power up del juego  
		miJuego.eliminarme(this);
	}
	public void setChoqueEntreEnemigo(Enemigo bola, Enemigo enemigo){
		estrategiaActual.recibirChoqueEnemigo(bola,enemigo);
	}
	public abstract void disparar();
	public int getVelocidadInicial() {
		return velocidadInicial;
	}
	
	
	
	
}
