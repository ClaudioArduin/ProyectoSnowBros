package Personajes;


import Estrategias.EstadoBasico;
import Estrategias.EstadoCongelado;
import Estrategias.EstadoDetenido;
import Fabricas.Ropero;
import Juego.Sonido;



public abstract class Enemigo extends Personaje{
	protected EstadoBasico estadoActual;
	protected EstadoBasico estadoOriginal;
	protected EstadoBasico estadoAux;
	protected boolean eliminado;
	protected int velocidadInicial;

	protected boolean congelado = false;
	protected boolean detenido = false;
	protected float tiempoCongeladoRestante;
	
	protected Sonido sonidoChoque;
	public Enemigo(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero,EstadoBasico estadoActual) {
		super(x, y, alto, ancho, ropero);
		this.estadoActual=estadoActual; 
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
	
	public void setEstado(EstadoBasico estado) {this.estadoActual = estado;}
	
	public void setChocarConPlataforma() {estadoActual.chocarConPlataforma();}
	
	public EstadoBasico getEstadoOriginal() {
		return estadoOriginal;
	} 
	
	public void detenerTemporalmente(int milisegundos) {
		
		if (!detenido) {
<<<<<<< HEAD
			estadoAux = estadoActual;
=======
			
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
	        setEstado(new EstadoDetenido(this)); 
	        detenido = true;  
	        
	    }
		tiempoCongeladoRestante = milisegundos / 1000.0f;
    }

	public void actualizar(float tiempoTranscurrido) {
	    if (detenido) {
	        tiempoCongeladoRestante -= tiempoTranscurrido;
	        if (tiempoCongeladoRestante <= 0) {
	        	if(congelado) {
	        		setEstado(new EstadoCongelado(this));
	        	}else {
	        		 setEstado(estadoAux);
	        	}
	            detenido = false;
	            tiempoCongeladoRestante = 0;
	        }
	        
	        return;     
	     }
	}

	public void eliminarme(){
		miNivel.getGeneradorRandomPowerUp().intentarGenerarPowerUpConEnemigo(x, y);
		darPuntaje();
		eliminado = true;
		miNivel.marcarParaEliminar(this); 
		miJuego.eliminarme(this);
	}

	public void setChoqueEntreEnemigo(Enemigo bola,Enemigo enemigo){
		estadoActual.recibirChoqueEnemigo(bola,enemigo);
	}
	
	public int getVelocidadInicial() {
		return velocidadInicial;
	}
	
	public void darPuntaje() {}
	
	public abstract void setImpactosNieve(int dano);
}