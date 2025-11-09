package Personajes;


import java.util.Random;

import Estrategias.EstrategiaBasicaDeMovimientoLateral;
import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaDetenerseADisparar;
import Estrategias.EstrategiaEscalera;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;



public class RanaDeFuego extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private static final int VELOCIDAD_ESCALERA = 5;
	private static final int PROBABILIDAD_DE_SUBIR_ESCALERA=75;// SOBRE 100
	protected int tiempoCaminando = 300;
	protected int tiempoDisparando = 30;
	protected int contadorCiclos = 120;
	protected enum EstadoAI {
        CAMINANDO,
        DISPARANDO,
		EN_ESCALERA
    }
	protected EstadoAI estadoActual = EstadoAI.CAMINANDO;
	protected EstrategiaDeMovimiento estrategiaCaminar = new EstrategiaBasicaDeMovimientoLateral();
    protected EstrategiaDetenerseADisparar estrategiaDisparar = new EstrategiaDetenerseADisparar();
	protected EstrategiaEscalera estrategiaEscalera;
	public RanaDeFuego(int x, int y, int ancho, int alto, int vI, Ropero roperoParaRanaDeFuego,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaRanaDeFuego, estrategiaActual);
		velocidadInicial=vI;
		estrategiaOriginal= new EstrategiaBasicaDeMovimientoLateral();
	}
	
	public void mover() {
		if(!congelado && !detenido) {
			contadorCiclos--;
			if(estadoActual == EstadoAI.DISPARANDO) {
				estrategiaDisparar.mover(this);
				if(contadorCiclos<=0) {
					estrategiaDisparar.resetearDispare();
					estadoActual = EstadoAI.CAMINANDO;
					contadorCiclos = tiempoCaminando;
				}
			}
			else {
				if(estadoActual == EstadoAI.EN_ESCALERA){
					estrategiaEscalera.mover(this);
					if(contadorCiclos<=0){
						estadoActual = EstadoAI.CAMINANDO;
						contadorCiclos = tiempoCaminando;
					}
				}else
				if(estadoActual == EstadoAI.CAMINANDO){
					estrategiaCaminar.mover(this);
					if(contadorCiclos<=0) {
						estadoActual = EstadoAI.DISPARANDO;
						contadorCiclos = tiempoDisparando;
						disparar();
					}
				}
				
			}
		}
		else {
			estrategiaActual.mover(this);
		}
	}
	
	public void setChocarConSensor(){
		estrategiaActual.chocarConSensor(this);
	}

	public void setChocarConSensorFinDeMapa(){
		estrategiaActual.chocarConSensorFinDeMapa(this);
	}

	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		if(miEstilo.getEstadoActual()==1) {
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
		}
	}

	public void setChoqueConEscalera(Escalera escalera){
	
		Random randomSalirDePlataforma = new Random();
		int decision = randomSalirDePlataforma.nextInt(100);
		if(decision<=PROBABILIDAD_DE_SUBIR_ESCALERA){
			int distanciaASubir=y-escalera.getY()+alto;
			contadorCiclos=(int) Math.ceil((double) distanciaASubir / VELOCIDAD_ESCALERA);
			estrategiaEscalera =new EstrategiaEscalera();
			estadoActual = EstadoAI.EN_ESCALERA;
			
		}
         
	}
	
	@Override
	public void setEstadoVisual(int estadoVisual) {
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	public void setContadorCiclos() {contadorCiclos=150;}
	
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
	
	@Override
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
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}

	public void disparar() {
		miJuego.disparar(this);
	}

}
