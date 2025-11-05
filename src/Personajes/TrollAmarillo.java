package Personajes;

import java.util.Random;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaSaltar;
import Estrategias.EstrategiaSaltarAbajo;
import Estrategias.EstrategiaTorllAmarillo;
import Estrategias.EstrategiaSemiCongelado;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;

public class TrollAmarillo extends Enemigo {
	protected EstrategiaDeMovimiento estrategiaActual;
	protected EstrategiaDeMovimiento estrategiaOriginal;    // Movimiento Lateral
    protected EstrategiaDeMovimiento estrategiaSaltar = new EstrategiaSaltar();
    protected EstrategiaDeMovimiento estrategiaSaltarAbajo = new EstrategiaSaltarAbajo();
    protected int tiempoRestanteEstrategia = 180;
	
	public TrollAmarillo(int x, int y, int ancho, int alto, int vI, Ropero roperoParaTrollAmarillo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaTrollAmarillo, estrategiaActual);
		this.estrategiaActual=estrategiaActual;	
		estrategiaOriginal = new EstrategiaTorllAmarillo();
	}
	public void setEstadoVisual(int estadoVisual){
		miEstilo.setEstadoActual(estadoVisual);
	}
	public void setX(int x) {
		this.x =x;
	}
	
	public void setY(int y) {
		this.y =y;
	}
	
	public void mover() {
		if(!congelado) {
			if (tiempoRestanteEstrategia >0) {
				tiempoRestanteEstrategia--;
			}
			if(tiempoRestanteEstrategia==0) {
				Random random = new Random();
				int decision = random.nextInt(100);
				if(decision<90) {
					estrategiaActual=estrategiaOriginal;
					tiempoRestanteEstrategia = 180 + random.nextInt(120);
				}
				else {
					if(random.nextBoolean()) {
						estrategiaActual = estrategiaSaltar;
					}
					else {
						estrategiaActual = estrategiaSaltarAbajo;
					}
				}
			}
			estrategiaActual.mover(this);
		}
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		if(miEstilo.getEstadoActual()==1) {
		miEstilo.setEstadoActual(1);
		}
		else {
			miEstilo.setEstadoActual(2);
		}
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {
		estrategiaActual.recibirGolpeParedDestructible(pared, this);
	}

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
		if(!congelado) {
			setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
			congelado=true;
		}
	}
	
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		reproducirSonidoChoque();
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
