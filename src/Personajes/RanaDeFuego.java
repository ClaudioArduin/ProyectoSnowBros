package Personajes;


import Estrategias.EstadoBasico;
import Estrategias.EstadoDisparando;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;



public class RanaDeFuego extends Disparador{
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	protected int tiempoCaminando = 300;
	protected int tiempoDisparando = 30;
	protected int contadorCiclos = 120;
    protected EstadoDisparando estrategiaDisparar = new EstadoDisparando(this);
	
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
	
	@Override
	public void setEstadoVisual(int estadoVisual) {
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	public void setContadorCiclos() {contadorCiclos=150;}
	
	public void setChoqueConParedDestructible(ParedDestructible pared) {estadoActual.recibirGolpeParedDestructible(pared);}
	
	public void setChoqueConTrampa() {estadoActual.recibirGolpeConTrampa();}

	public void setImpactosDeNieve() {
		estadoActual.recibirImpactoDeNieve();
		if(!congelado) {	
			congelado=true;
		}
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
	@Override
	public void visitar(Jefe b) {}

	public void disparar() {
		miJuego.disparar(this);
	}
	
}
