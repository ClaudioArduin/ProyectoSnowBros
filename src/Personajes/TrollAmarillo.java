package Personajes;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaTorllAmarillo;
import Fabricas.Ropero;
import Juego.Visitor;

public class TrollAmarillo extends Enemigo implements Transformable{
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private Ropero ropero;
	private boolean ignoraPlataformas;
	
	public TrollAmarillo(int x, int y, int ancho, int alto, Ropero roperoParaTrollAmarillo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto, ancho, roperoParaTrollAmarillo, estrategiaActual);
		this.estrategiaActual=estrategiaActual;	
		this.ropero=roperoParaTrollAmarillo;
		this.ignoraPlataformas = false;
		estrategiaOriginal = new EstrategiaTorllAmarillo();
	}
	public void setIgnorarPlataforma(boolean decide){
		this.ignoraPlataformas=decide;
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
	@Override
	public void disparar() {
		// TODO Auto-generated method stub
		//no hace nada
	}


}
