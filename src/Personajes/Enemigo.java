package Personajes;

import Estrategias.EstadoBasico;
import Estrategias.EstadoDetenido;
import Fabricas.Ropero;
import Juego.Sonido;



public abstract class Enemigo extends Personaje{
	protected EstadoBasico estrategiaActual;
	protected EstadoBasico estrategiaOriginal;
	protected boolean eliminado;
	protected int velocidadInicial;

	protected boolean congelado = false;
	protected boolean detenido = false;
	protected float tiempoCongeladoRestante;

	protected Sonido sonidoChoque;
	public Enemigo(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero,EstadoBasico estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		this.estrategiaActual=estrategiaActual;
		velocidadY=5;
		velocidadX=velocidadInicial;
		this.velocidadInicial=velocidadInicial;
		tiempoCongeladoRestante=0.0f;
		sonidoChoque= new Sonido("colisionBroEnemigo.wav");
		
	}
 
	public void reproducirSonidoChoque() {
        if (sonidoChoque != null) {
            sonidoChoque.reproducir();
        }
    }
	public void setCongelado(boolean congelado){this.congelado=congelado;}
	
	public void setEstrategiaDeMovimiento(EstadoBasico estrategia) {this.estrategiaActual = estrategia;}
	
	public void setChocarConPlataforma() {estrategiaActual.chocarConPlataforma(this);}
	
	public EstadoBasico getEstrategiaOriginal() {
		return estrategiaOriginal;
	} 
	
	public void detenerTemporalmente(int milisegundos) {
		if (!detenido) {
	        setEstrategiaDeMovimiento(new EstadoDetenido()); 
	        detenido = true;  
	    }
		tiempoCongeladoRestante = milisegundos / 1000.0f;
    }

	public void actualizar(float tiempoTranscurrido) {
	    if (detenido) {
	        tiempoCongeladoRestante -= tiempoTranscurrido;
	        if (tiempoCongeladoRestante <= 0) {
	            setEstrategiaDeMovimiento(estrategiaOriginal); 
	            detenido = false;
	            tiempoCongeladoRestante = 0;
	        }
	        return; 
	    }
	}

	public void eliminarme(){	
		eliminado = true;
		miNivel.marcarParaEliminar(this); 
		miJuego.eliminarme(this);
	}

	public void setChoqueEntreEnemigo(Enemigo bola,Enemigo enemigo){
		estrategiaActual.recibirChoqueEnemigo(bola,enemigo);
	}
	public int getVelocidadInicial() {
		return velocidadInicial;
	}
	

}