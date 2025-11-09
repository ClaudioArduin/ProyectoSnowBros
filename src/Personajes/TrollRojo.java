package Personajes;

import java.util.Random;

import Estrategias.EstrategiaBasicaDeMovimientoLateral;
import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaEscalera;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;

public class TrollRojo extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private static final int VELOCIDAD_ESCALERA= 5;
	private static final int PROBABILIDAD_DE_SUBIR_ESCALERA=75;// SOBRE 100

	protected boolean enEscalera=false;
	protected int ciclosParaSubirEscalera;
	
	public TrollRojo(int x, int y, int ancho, int alto, int vI, Ropero roperoTrollRojo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoTrollRojo, estrategiaActual);
		estrategiaOriginal = new EstrategiaBasicaDeMovimientoLateral();
	}
	
	public void mover() {
		if(ciclosParaSubirEscalera>0) {
			ciclosParaSubirEscalera--;
		}
		if(enEscalera&&ciclosParaSubirEscalera<=0){
			enEscalera=false;
			estrategiaActual=estrategiaOriginal;
		}
  		estrategiaActual.mover(this);
		
	}
	
	public void setEstadoVisual(int estadoVisual){miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChocarConSensor(){
		estrategiaActual.chocarConSensor(this);
	}
	
	public void setChocarConSensorFinDeMapa(){
		estrategiaActual.chocarConSensorFinDeMapa(this);
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	public void setChoqueConEscalera(Escalera escalera){
		
		Random randomSalirDePlataforma = new Random();
		int decision = randomSalirDePlataforma.nextInt(100);
		if(decision<=PROBABILIDAD_DE_SUBIR_ESCALERA){
			enEscalera=true;
			int distanciaASubir=y-escalera.getY()+alto;
			ciclosParaSubirEscalera=(int) Math.ceil((double) distanciaASubir / VELOCIDAD_ESCALERA);
			EstrategiaEscalera estrategiaEscalera =new EstrategiaEscalera();
			estrategiaActual=estrategiaEscalera;
		}
        
	}

	public void setChoqueConParedDestructible(ParedDestructible pared) {estrategiaActual.recibirGolpeParedDestructible(pared, this);}
	public void setChoqueConTrampa() {estrategiaActual.recibirGolpeConTrampa(this);}
	
	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
		if(!congelado) {
			congelado=true;
		}
	}
	
	public void darPuntaje() {
		miNivel.darPuntaje(150);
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