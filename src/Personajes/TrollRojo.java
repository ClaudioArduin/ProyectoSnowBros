package Personajes;

import Estrategias.EstadoMoviendoLateral;
import Estrategias.EstadoBasico;
import java.util.Random;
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
	
	public TrollRojo(int x, int y, int ancho, int alto, int velocidadInicial, Ropero roperoTrollRojo,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, velocidadInicial, roperoTrollRojo, estadoActual);
		estadoOriginal = new EstadoMoviendoLateral(this);
	}
	
	public void mover() {
		if(ciclosParaSubirEscalera>0) {
			ciclosParaSubirEscalera--;
		}
		if(enEscalera&&ciclosParaSubirEscalera<=0){
			enEscalera=false;
			estadoActual=estadoOriginal;
		}
  		estadoActual.mover();
	}
	
	public void setEstadoVisual(int estadoVisual){miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChocarConSensor(){
		estadoActual.chocarConSensor();
	}
	
	public void setChocarConSensorFinDeMapa(){
		estadoActual.chocarConSensorFinDeMapa(this);
	}
	
	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estadoActual.recibirGolpeParedDestructible(pared);}
	public void setChoqueConTrampa() {estadoActual.recibirGolpeConTrampa();}
	public void setChoqueConEscalera(Escalera escalera){
		
		Random randomParaUsarEscalera = new Random();
		int decision = randomParaUsarEscalera.nextInt(100);
		if(decision<=PROBABILIDAD_DE_SUBIR_ESCALERA){
			estadoActual.chocarConEscalera(escalera); 
		}
	}
	public void setImpactosDeNieve() {
		estadoActual.recibirImpactoDeNieve();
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
<<<<<<< HEAD
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
}