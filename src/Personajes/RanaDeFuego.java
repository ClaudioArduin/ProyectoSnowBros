package Personajes;


import Estrategias.EstadoBasico;
import Estrategias.EstadoDisparando;
import Estrategias.EstadoEscalera;
import java.util.Random;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;



public class RanaDeFuego extends Disparador{
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	private static final int PROBABILIDAD_DE_SUBIR_ESCALERA=75;// SOBRE 100
	protected EstadoEscalera estadoEscalera;
    protected EstadoDisparando estadoDisparar = new EstadoDisparando(this);
	
	public RanaDeFuego(int x, int y, int ancho, int alto, int vI, Ropero roperoParaRanaDeFuego,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, vI, roperoParaRanaDeFuego, estadoActual);
		velocidadInicial=vI;
		estadoOriginal= new EstadoDisparando(this);
	}
	
	public void mover() {
		estadoActual.mover();
	}
	
	public void setChocarConSensor(){
		estadoActual.chocarConSensor();
	}

	public void setChocarConSensorFinDeMapa(){
		estadoActual.chocarConSensorFinDeMapa(this);
	}

	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
		if(miEstilo.getEstadoActual()==1) {
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
		}
	}

	public void setChoqueConEscalera(Escalera escalera){
	
		Random randomParaUsarEscalera = new Random();
		int decision = randomParaUsarEscalera.nextInt(100);
		if(decision<=PROBABILIDAD_DE_SUBIR_ESCALERA){
			estadoActual.chocarConEscalera(escalera); 
		}
	}
	
	@Override
	public void setEstadoVisual(int estadoVisual) {
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estadoActual.recibirGolpeParedDestructible(pared);}
	
	public void setChoqueConTrampa() {estadoActual.recibirGolpeConTrampa();}

	public void setImpactosDeNieve() {
		estadoActual.recibirImpactoDeNieve();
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
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueEntreEnemigo(this,b);
	}
	@Override
	public void visitar(Fantasma b) {}
<<<<<<< HEAD

=======
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git

	public void disparar() {
		miJuego.disparar(this);
	}

	@Override
<<<<<<< HEAD
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		// TODO Auto-generated method stub
		
	}
	
}
