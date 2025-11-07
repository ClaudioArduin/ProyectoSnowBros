package Personajes;

import Estrategias.EstrategiaBasicaDeMovimientoLateral;
import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaSemiCongelado;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;

public class TrollRojo extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	public TrollRojo(int x, int y, int ancho, int alto, int vI, Ropero roperoTrollRojo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoTrollRojo, estrategiaActual);
		estrategiaOriginal = new EstrategiaBasicaDeMovimientoLateral();
	}
	
	public void mover() {
  		estrategiaActual.mover(this);
	}
	
	public void setEstadoVisual(int estadoVisual){miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChocarConSensor(){
		estrategiaActual.chocarConSensor(this);
	}
	
	public void setChocarConSensorFinDeMapa(){
		estrategiaActual.chocarConSensor(this);
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estrategiaActual.recibirGolpeParedDestructible(pared, this);}
	public void setChoqueConTrampa() {estrategiaActual.recibirGolpeConTrampa(this);}

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
		if(!congelado) {
			congelado=true;
		}
	}
	
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	public void visitar(Bro b) {
		reproducirSonidoChoque();
		estrategiaActual.recibirColisionConBro(this,b);
		System.out.println(estrategiaActual);
		miJuego.setVida(b.getVida());
	}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(TrollRojo b) {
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
}