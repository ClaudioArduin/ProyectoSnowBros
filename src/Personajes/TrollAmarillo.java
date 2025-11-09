package Personajes;

import java.util.Random;

import Estrategias.EstadoBasico;
import Estrategias.EstadoSaltando;
import Estrategias.EstadoSaltandoAbajo;
import Estrategias.EstadoSaltoAleatorio;
import Estrategias.EstadoSemiCongelado;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;

public class TrollAmarillo extends Enemigo {  
    protected EstadoBasico estrategiaSaltar = new EstadoSaltando(this);
    protected EstadoBasico estrategiaSaltarAbajo = new EstadoSaltandoAbajo(this);
    protected int tiempoRestanteEstrategia = 180;
	
	public TrollAmarillo(int x, int y, int ancho, int alto, int velocidadInicial, Ropero roperoParaTrollAmarillo,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, velocidadInicial, roperoParaTrollAmarillo, estadoActual);
		estadoOriginal = new EstadoSaltoAleatorio();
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
					estadoActual=estadoOriginal;
					tiempoRestanteEstrategia = 180 + random.nextInt(120);
				}
				else {
					estadoActual = (random.nextBoolean()) ? estrategiaSaltar : estrategiaSaltarAbajo;
				}
			}
			estadoActual.mover();
		}
	}
	
	public void setEstadoVisual(int estadoVisual){
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	public void setChocarConSensor(){
		estadoActual.chocarConSensor();
	}
	
	public void setChocarConSensorFinDeMapa(){
		estadoActual.chocarConSensorFinDeMapa(this);
	}

	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? 1 : 2);
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estadoActual.recibirGolpeParedDestructible(pared);}
	
	public void setChoqueConTrampa() {
		estadoActual.recibirGolpeConTrampa();
	}

	public void setImpactosDeNieve() {
		estadoActual.recibirImpactoDeNieve();
		if(!congelado) {
			setEstado(new EstadoSemiCongelado(this));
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
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}


}
