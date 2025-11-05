package Proyectil;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoFuego extends Proyectil{
	
	public DisparoFuego(int x, int y, int ancho, int alto, Ropero ropero, int direccion) {
		super(x, y, ancho, alto, ropero, direccion);
		tiempoDeVida=800;
		velocidad= 8*direccion;
		if(direccion==1) {
			miEstilo.setEstadoActual(0);
		}
		else {
			miEstilo.setEstadoActual(1);
		}
	}

	@Override
	public void mover() {
		//Actualiza posicion
		x += velocidad;
		//resta tiempo de vida
		tiempoDeVida-=20;
		if(tiempoDeVida<=0) {
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
		}
	}

	@Override
	public void notificarObserver() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'notificarObserver'");
	}

	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
		b.setX(0);
		b.setY(0);
		miJuego.setVida(b.getVida());
		miNivel.marcarParaEliminar((ElementoJuego) this);
		miJuego.eliminarme(this);
	}

	@Override
	public void visitar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(TrollRojo b) {
		// TODO Auto-generated method stub
	}

	@Override
	public void visitar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

}
