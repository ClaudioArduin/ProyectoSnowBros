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
	//atributos agregados ya que saque el timer
	//y el power up verde congela enemigos
	protected boolean congelado = false;
	protected boolean detenido = false;
	protected float tiempoCongeladoRestante;
	protected EstrategiaDeMovimiento estrategiaCongelada;
	//atributo para que cuando colisiona con el bro haga sonido
	protected Sonido sonidoChoque;
	public Enemigo(int x, int y, int alto, int ancho, int vI, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero);
		this.estrategiaActual=estrategiaActual;
		velocidadY=5; //Velocidad lenta para movimiento basico
		velocidadX=vI;
		velocidadInicial=vI; 
		estrategiaCongelada = new EstrategiaDetenida();
		tiempoCongeladoRestante=0.0f;
		sonidoChoque= new Sonido("colisionBroEnemigo.wav");
		
	}
	//sonido 
	public void reproducirSonidoChoque() {
        if (sonidoChoque != null) {
            sonidoChoque.reproducir();
        }
    }
	public void setCongelado(boolean congelado){
		this.congelado=congelado;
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
		if (!detenido) {
	        setEstrategiaDeMovimiento(estrategiaCongelada); // Aplicar estrategia detenida
	        detenido = true;
	        tiempoCongeladoRestante = milisegundos / 1000.0f;
	    } else {
	        // Si ya está congelado, refrescar duración
	        tiempoCongeladoRestante = milisegundos / 1000.0f;
	    }
    }
	//metodo util para cuando usemos power up verde
	public void actualizar(float tiempoTranscurrido) {
	    if (detenido) {
	        tiempoCongeladoRestante -= tiempoTranscurrido;
	        if (tiempoCongeladoRestante <= 0) {
	            setEstrategiaDeMovimiento(estrategiaOriginal); // Restaurar movimiento
	            detenido = false;
	            tiempoCongeladoRestante = 0;
	        }
	        return; // No moverse mientras está congelado
	    }
	}

	public void eliminarme(){
		
		eliminado = true;
		//avisa al nivel que el elemento debe ser eliminado del mapa
		miNivel.marcarParaEliminar(this);
		//elimina el power up del juego  
		miJuego.eliminarme(this);
	}
	public void setChoqueEntreEnemigo(Enemigo bola, Enemigo enemigo){
		//estrategiaActual.recibirChoqueEnemigo(bola,enemigo);
	}
	public int getVelocidadInicial() {
		return velocidadInicial;
	}
	
	
	
	
}