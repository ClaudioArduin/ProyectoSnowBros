package Personajes;

import Estrategias.EstrategiaBasicaDeMovimientoLateral;
import Estrategias.EstrategiaDeMovimiento;
import Fabricas.Ropero;
import Juego.Visitor;

public class TrollRojo extends Enemigo implements Transformable{
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private Ropero ropero;
	public TrollRojo(int x, int y, int alto, int ancho, Ropero ropero,EstrategiaDeMovimiento estrategiaActual) {
		super(x, y, alto, ancho, ropero, estrategiaActual);
		this.ropero=ropero;
		this.estrategiaActual=estrategiaActual;
		estrategiaOriginal = new EstrategiaBasicaDeMovimientoLateral();
	}
	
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
		miEstilo.setEstadoActual(CAMINANDO_DERECHA);
		}
		else {
			miEstilo.setEstadoActual(CAMINANDO_IZQUIERDA);
		}
	}

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
	}
	
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		estrategiaActual.recibirColisionConBro(this,b);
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
		b.setChoqueEntreEnemigo(b,this);
	}
	@Override
	public void visitar(Fantasma b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Jefe b) {}

	@Override
	public void disparar() {
		// TODO Auto-generated method stub
		//no hace nada
	}
}