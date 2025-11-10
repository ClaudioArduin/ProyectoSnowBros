package PowerUps;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Azul extends PowerUp {
	protected int velocidadAgregado = 2;
	public Azul(int x, int y, int alto, int ancho, Ropero crearRoperoAzul, String archivoSonido, int p) {
		super(x, y, alto, ancho, crearRoperoAzul, "powerUp.wav", p);
	}
	@Override
	public void visitar(Bro b) {
	        reproducirSonido();
	        b.aplicarEfectoVelocidadTemporal(velocidadAgregado, tiempoEfecto);
	        b.aumentarPuntaje(this.getPuntaje());
	        miJuego.setPuntaje(b.getPuntaje());
	        miNivel.marcarParaEliminar(this);
	        miJuego.eliminarme(this);
	        miJuego.setVelocidad(b.getVelocidad());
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
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}
}