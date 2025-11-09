package Personajes;

import Estrategias.EstadoFlotante;
import Estrategias.EstadoBasico;
import Estrategias.EstadoFlotante;
import Fabricas.Ropero;
import Juego.Visitor;

public class Calabaza extends Enemigo{
	
	protected int tiempoHastaFantasma;
	
	public Calabaza(int x, int y, int ancho, int alto, int vI, Ropero roperoParaCalabaza,EstadoBasico estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaCalabaza, estrategiaActual);
		estrategiaOriginal = new EstadoFlotante();
		tiempoHastaFantasma=1000;
	}
	
	public void mover() {
		tiempoHastaFantasma--;
		if(tiempoHastaFantasma==0) {
			miJuego.generarFantasma(x, y);
		}
		estrategiaActual.mover(this);
	}
	
	@Override
	public void setEstadoVisual(int estadoVisual) {miEstilo.setEstadoActual(estadoVisual);}
	
	public void setChoqueConPared() {
		estrategiaActual.recibirGolpePared(this);
	}
	
	public void setImpactosDeNieve() {
		estrategiaActual.recibirImpactoDeNieve(this);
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
