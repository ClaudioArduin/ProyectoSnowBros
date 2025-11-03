package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;

public class TrollRojo extends Enemigo implements Transformable{
	int velocidad;
	private Ropero ropero;
	public TrollRojo(int x, int y, int alto, int ancho, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero, estrategiaActual);
		this.ropero=ropero;
		this.estrategiaActual=estrategiaActual;
		//velocidadX = 5;
	}
	//
	public void setEstadoVisual(int estadoVisual){
		ropero.setEstadoActual(estadoVisual);
	}
	
	public void setX(int x) {
		this.x =x;
	}
	
	public void setY(int y) {
		this.y =y;
	}
	
	public void mover() {
  		estrategiaActual.mover(this);
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		if(miEstilo.getEstadoActual()==1) {
			miEstilo.setEstadoActual(2);
		}
		else {
			miEstilo.setEstadoActual(1);
		}
	}

	/*
	public void setColisionConBro() {
		estrategiaActual.recibirColisionConBro(this);
	}
	*/
	

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
	}
	
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		/*b.disminuirVida();
		b.setX(0);
		b.setY(0);
		*/
		estrategiaActual.recibirColisionConBro(this,b);
		miJuego.setVida(b.getVida());
	}
	
	@Override
	public void visitar(TrollAmarillo b) {}
	@Override
	public void visitar(TrollRojo b) {}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}
}