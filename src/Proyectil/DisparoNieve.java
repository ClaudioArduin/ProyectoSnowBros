package Proyectil;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoNieve extends Proyectil{
	
	protected int danio=1;
	
	public DisparoNieve(int x, int y, int ancho, int alto, Ropero ropero, int direccion, int d) {
		super(x, y, ancho, alto, ropero, direccion);
		danio=d;
		tiempoDeVida=500;
		velocidad = 10*direccion;
		ropero.setEstadoActual(danio);
	}
	
	

	@Override
	public void mover() {
		x += velocidad;
		tiempoDeVida-=20;
		if(tiempoDeVida<=0) {
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
		}
}

	@Override
	public void notificarObserver() {}
	
	public void setDano(int d) {
		danio=d;
	}
	
	@Override
	public void visitar(Bro b) {}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
	}
	@Override
	public void visitar(Calabaza b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(Fantasma b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(Moghera b) {
		b.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
	}

	public void visitar(Kamakichi kamakichi) {
		kamakichi.setImpactosNieve(danio);
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
	}
}
