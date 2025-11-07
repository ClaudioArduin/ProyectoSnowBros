package Personajes;


import Estrategias.EstrategiaDeMovimiento;
import Estrategias.EstrategiaFlotante;
import Fabricas.Ropero;
import Juego.Visitor;

public class Fantasma extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	public Fantasma(int x, int y, int ancho, int alto, int vI, Ropero roperoParaFantasma,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaFantasma, estrategiaActual);
		estrategiaOriginal = new EstrategiaFlotante();
	}

	@Override
	public  void setEstadoVisual(int estadoVisual) {miEstilo.setEstadoActual(estadoVisual);}
	
	public void setImpactosDeNieve() {estrategiaActual.recibirImpactoDeNieve(this);}
	
	public void mover() {
		estrategiaActual.mover(this);
	}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}
	@Override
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
