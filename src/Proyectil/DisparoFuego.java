package Proyectil;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
<<<<<<< HEAD
import Personajes.Jefe;
=======
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoFuego extends Proyectil{
	
	public DisparoFuego(int x, int y, int ancho, int alto, Ropero ropero, int direccion) {
		super(x, y, ancho, alto, ropero, direccion);
		tiempoDeVida=800;
		velocidad= 8*direccion;
		miEstilo.setEstadoActual((direccion==1) ? 0 : 1);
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
	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
		miJuego.setVida(b.getVida());
		miNivel.marcarParaEliminar((ElementoJuego) this);
		miJuego.eliminarme(this);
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
<<<<<<< HEAD
	public void visitar(Kamakichi b) {
=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

	
}
