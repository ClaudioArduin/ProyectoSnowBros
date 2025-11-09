package Personajes;

import Estrategias.EstadoMoviendoLateral;
import Estrategias.EstadoBasico;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;

public class TrollRojo extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	public TrollRojo(int x, int y, int ancho, int alto, int velocidadInicial, Ropero roperoTrollRojo,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, velocidadInicial, roperoTrollRojo, estadoActual);
		estadoOriginal = new EstadoMoviendoLateral(this);
	}
	
	public void mover() {
  		estadoActual.mover();
	}
	
	public void setEstadoVisual(int estadoVisual){miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChocarConSensor(){
		estadoActual.chocarConSensor();
	}
	
	public void setChocarConSensorFinDeMapa(){
		estadoActual.chocarConSensorFinDeMapa(this);
	}
	
	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estadoActual.recibirGolpeParedDestructible(pared);}
	public void setChoqueConTrampa() {estadoActual.recibirGolpeConTrampa();}

	public void setImpactosDeNieve() {
		estadoActual.recibirImpactoDeNieve();
		if(!congelado) {
			congelado=true;
		}
	}
	
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		reproducirSonidoChoque();
		estadoActual.recibirColisionConBro(b);
		miJuego.setVida(b.getVida());
	}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Calabaza b) {
		//b.setChoqueEntreEnemigo(); CREO QUE NO VA
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Fantasma b) {
		
	}
	@Override
	public void visitar(Jefe b) {}
}