package Personajes;

import Estrategias.EstadoFlotante;
import Estrategias.EstadoBasico;
import Fabricas.Ropero;
import Juego.Visitor;

public class Calabaza extends Enemigo{
	
	protected int tiempoHastaFantasma;
	
	public Calabaza(int x, int y, int ancho, int alto, int vI, Ropero roperoParaCalabaza,EstadoBasico estadoActual) {
		super(x,y,alto,ancho, vI, roperoParaCalabaza, estadoActual);
		estadoOriginal = new EstadoFlotante();
		tiempoHastaFantasma=1000;
	}
	
	public void mover() {
		tiempoHastaFantasma--;
		if(tiempoHastaFantasma==0) {
			miJuego.generarFantasma(x, y);
		}
		estadoActual.mover();
	}
	
	@Override
	public void setEstadoVisual(int estadoVisual) {miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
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

	@Override
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setImpactosNieve(int dano) {
		estadoActual.recibirImpactoDeNieve(dano);
	}

}
