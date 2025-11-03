package Proyectil;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.EstrategiaBasicaDeMovimientoCaida;
import Personajes.EstrategiaDeMovimiento;
import Personajes.EstrategiaSemiCongelado;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoNieve extends Proyectil{
	
	public DisparoNieve(int x, int y, int ancho, int alto, Ropero ropero, int direccion) {
		super(x, y, ancho, alto, ropero, direccion);
		tiempoDeVida=500;
		estaVivo=true;
		velocidad = 10*direccion;
		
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
	public void visitar(Bro b) {}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setImpactosDeNieve();
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setImpactosDeNieve();
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
	}
	@Override
	public void visitar(Calabaza b) {
		b.setImpactosDeNieve();
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setImpactosDeNieve();
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}

	@Override
	public void visitar(Fantasma b) {
		b.setImpactosDeNieve();
		miNivel.marcarParaEliminar(this);
		miJuego.eliminarme(this);
		
	}

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

}
