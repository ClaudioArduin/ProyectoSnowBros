package Personajes;

import java.util.Random;

import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaEscalera;
import Estrategias.EstrategiaSaltar;
import Estrategias.EstrategiaSaltarAbajo;
import Estrategias.EstrategiaTorllAmarillo;
import Estrategias.EstrategiaSemiCongelado;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;

public class TrollAmarillo extends Enemigo {  
    private static final int VELOCIDAD_ESCALERA = 5;
	private static final int PROBABILIDAD_DE_SUBIR_ESCALERA=75;// SOBRE 100
	protected EstrategiaDeMovimiento estrategiaSaltar = new EstrategiaSaltar();
    protected EstrategiaDeMovimiento estrategiaSaltarAbajo = new EstrategiaSaltarAbajo();
    protected int tiempoRestanteEstrategia = 80;
	protected int tiempoDeSaltos = 50/10;
	protected boolean enEscalera=false;
	
	public TrollAmarillo(int x, int y, int ancho, int alto, int vI, Ropero roperoParaTrollAmarillo,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaTrollAmarillo, estrategiaActual);
		estrategiaOriginal = new EstrategiaTorllAmarillo();
	}
	
	public void mover() {
		if(!congelado) {
			if (tiempoRestanteEstrategia >0) {
				tiempoRestanteEstrategia--;
			}
			if(tiempoRestanteEstrategia==0) {
				Random random = new Random();
				int decision = random.nextInt(100);
				if(decision<100) {
					if(enEscalera&&tiempoRestanteEstrategia<=0){
						enEscalera=false;
						estrategiaActual=estrategiaOriginal;
					}else{
						estrategiaActual=estrategiaOriginal;
						tiempoRestanteEstrategia = 180 + random.nextInt(120);
					}
				}
				else {
					estrategiaActual = (random.nextBoolean()) ? estrategiaSaltar : estrategiaSaltarAbajo;
					tiempoRestanteEstrategia=tiempoDeSaltos;
				}
			}
			estrategiaActual.mover(this);
		}
	}
	
	public void setEstadoVisual(int estadoVisual){
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	public void setChocarConSensor(){
		estrategiaActual.chocarConSensor(this);
	}
	
	public void setChocarConSensorFinDeMapa(){
		estrategiaActual.chocarConSensorFinDeMapa(this);
	}

	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? 1 : 2);
	}

	public void setChoqueConEscalera(Escalera escalera){
		
		Random randomSalirDePlataforma = new Random();
		int decision = randomSalirDePlataforma.nextInt(100);
		if(decision<=PROBABILIDAD_DE_SUBIR_ESCALERA){
			enEscalera=true;
			int distanciaASubir=y-escalera.getY()+alto;
			tiempoRestanteEstrategia=(int) Math.ceil((double) distanciaASubir / VELOCIDAD_ESCALERA);
			EstrategiaEscalera estrategiaEscalera =new EstrategiaEscalera();
			estrategiaActual=estrategiaEscalera;
		}
        
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estrategiaActual.recibirGolpeParedDestructible(pared, this);}
	
	public void setChoqueConTrampa() {
		estrategiaActual.recibirGolpeConTrampa(this);
	}

	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
		if(!congelado) {
			setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
			congelado=true;
		}
	}
	
	public void darPuntaje() {
		miNivel.darPuntaje(300);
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
