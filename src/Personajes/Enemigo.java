package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaDetenida;
import Fabricas.Ropero;
import Juego.Sonido;



public abstract class Enemigo extends Personaje{
	protected EstrategiaDeMovimiento estrategiaActual;
	protected EstrategiaDeMovimiento estrategiaOriginal;
	protected boolean eliminado;
	protected int velocidadInicial;

	protected boolean congelado = false;
	protected boolean detenido = false;
	protected float tiempoCongeladoRestante;
	protected EstrategiaDeMovimiento estrategiaCongelada;

	protected Sonido sonidoChoque;
	public Enemigo(int x, int y, int alto, int ancho, int vI, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		this.estrategiaActual=estrategiaActual;
		velocidadY=5;
		velocidadX=vI;
		velocidadInicial=vI; 
		estrategiaCongelada = new EstrategiaDetenida();
		tiempoCongeladoRestante=0.0f;
		sonidoChoque= new Sonido("colisionBroEnemigo.wav");
		
	}
 
	public void reproducirSonidoChoque() {
        if (sonidoChoque != null) {
            sonidoChoque.reproducir();
        }
    }
	public void setCongelado(boolean congelado){this.congelado=congelado;}
	
	public void setEstrategiaDeMovimiento(EstrategiaDeMovimiento estrategia) {this.estrategiaActual = estrategia;}
	
	public void setChocarConPlataforma() {estrategiaActual.chocarConPlataforma(this);}
	
	public void setChoqueEntreEnemigo(Enemigo bola, Enemigo enemigo){estrategiaActual.recibirChoqueEnemigo(bola,enemigo);}
	
	public int getVelocidadInicial() {return velocidadInicial;}
	
	public EstrategiaDeMovimiento getEstrategiaOriginal() {
		return estrategiaOriginal;
	} 
	
	public void detenerTemporalmente(int milisegundos) {
		if (!detenido) {
	        setEstrategiaDeMovimiento(estrategiaCongelada); 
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
<<<<<<< HEAD
	}	
=======
	}
	public void setChoqueEntreEnemigo(Enemigo bola, Enemigo enemigo){
		//estrategiaActual.recibirChoqueEnemigo(bola,enemigo);
	}
	public int getVelocidadInicial() {
		return velocidadInicial;
	}
	
	
	
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
	
}