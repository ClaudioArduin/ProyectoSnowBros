package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaDetenerseADisparar;
import Fabricas.Ropero;
import Juego.Visitor;



public class RanaDeFuego extends Enemigo implements Transformable{
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private Ropero ropero;
	public RanaDeFuego(int x, int y, int ancho, int alto, Ropero roperoParaRanaDeFuego,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, roperoParaRanaDeFuego, estrategiaActual);
		this.estrategiaActual=estrategiaActual;	
		this.ropero=roperoParaRanaDeFuego;
		estrategiaOriginal= new EstrategiaDetenerseADisparar();
	}

	
	@Override
	public void setEstadoVisual(int estadoVisual) {
		ropero.setEstadoActual(estadoVisual);
	}
	
	
	public void mover() {
  		estrategiaActual.mover(this);
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		if(miEstilo.getEstadoActual()==1) {
		miEstilo.setEstadoActual(CAMINANDO_DERECHA);
		}
		else {
			miEstilo.setEstadoActual(CAMINANDO_IZQUIERDA);
		}
	}

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
	}

	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		estrategiaActual.recibirColisionConBro(this,b);
		miJuego.setVida(b.getVida());
	}

	@Override
	public void visitar(TrollAmarillo b) {}
	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueEntreEnemigo(b,this);
	}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}


	@Override
	public void disparar() {
		miJuego.disparar(this);
	}

}
