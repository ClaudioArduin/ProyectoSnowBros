package Personajes;


import Estrategias.EstadoBasico;
import Estrategias.EstadoFlotante;
import Fabricas.Ropero;
import Juego.Visitor;

public class Fantasma extends Enemigo {
	private static final int CAMINANDO_DERECHA = 2;
	private static final int CAMINANDO_IZQUIERDA = 1;
	public Fantasma(int x, int y, int ancho, int alto, int velocidadInicial, Ropero roperoParaFantasma,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, velocidadInicial, roperoParaFantasma, estadoActual);
		estadoOriginal = new EstadoFlotante();
	}

	@Override
	public  void setEstadoVisual(int estadoVisual) {miEstilo.setEstadoActual(estadoVisual);}
	
	public void mover() {
		estadoActual.mover();
	}
	
	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
		miEstilo.setEstadoActual((miEstilo.getEstadoActual()==1) ? CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
	}
	
	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}
	@Override
	public void visitar(Bro b) {
		reproducirSonidoChoque();
		estadoActual.recibirColisionConBro(b);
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
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}


	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setImpactosNieve(int dano) {
		estadoActual.recibirImpactoDeNieve(dano);
	}

}
