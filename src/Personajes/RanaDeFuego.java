package Personajes;

import Estrategias.EstrategiaBasicaDeMovimientoCaida;
import Estrategias.EstrategiaBasicaDeMovimientoLateral;
import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaDetenerseADisparar;
import Estrategias.EstrategiaSemiCongelado;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.ParedDestructible;



public class RanaDeFuego extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	protected int tiempoCaminando = 300;
	protected int tiempoDisparando = 30;
	protected int contadorCiclos = 120;
	protected enum EstadoAI {
        CAMINANDO,
        DISPARANDO
    }
	protected EstadoAI estadoActual = EstadoAI.CAMINANDO;
	protected EstrategiaDeMovimiento estrategiaCaminar = new EstrategiaBasicaDeMovimientoLateral();
    protected EstrategiaDetenerseADisparar estrategiaDisparar = new EstrategiaDetenerseADisparar();
	public RanaDeFuego(int x, int y, int ancho, int alto, int vI, Ropero roperoParaRanaDeFuego,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaRanaDeFuego, estrategiaActual);
		this.estrategiaActual=estrategiaActual;
		velocidadInicial=3;
		estrategiaOriginal= new EstrategiaBasicaDeMovimientoLateral();
	}

	@Override
	public void setEstadoVisual(int estadoVisual) {
		miEstilo.setEstadoActual(estadoVisual);
	}
	
	
	public void mover() {
		if(!congelado) {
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
				estrategiaCaminar.mover(this);
				if(contadorCiclos<=0) {
					estadoActual = EstadoAI.DISPARANDO;
					contadorCiclos = tiempoDisparando;
					disparar();
				}
			}
		}
		else {
			estrategiaActual.mover(this);
		}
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

	public void setContadorCiclos() {
		contadorCiclos=150;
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
	public void visitar(TrollAmarillo b) {}
	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueEntreEnemigo(b,this);
	}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}


	public void disparar() {
		miJuego.disparar(this);
	}

}
