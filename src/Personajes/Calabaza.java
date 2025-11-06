package Personajes;

import Estrategias.EstrategiaCalabaza;
import Estrategias.EstrategiaDeMovimiento;
import Fabricas.Ropero;
import Juego.Visitor;

public class Calabaza extends Enemigo{
	
	public Calabaza(int x, int y, int ancho, int alto, int vI, Ropero roperoParaCalabaza,EstrategiaDeMovimiento estrategiaActual) {
		super(x,y,alto,ancho, vI, roperoParaCalabaza, estrategiaActual);
		estrategiaOriginal = new EstrategiaCalabaza();
	}
	
	public void mover() {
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
