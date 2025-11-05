package PowerUps;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Azul extends PowerUp {
	protected int velocidadAgregado = 2;
	public Azul(int x, int y, int alto, int ancho, Ropero crearRoperoAzul, String archivoSonido) {
		// TODO Auto-generated constructor stub
		super(x, y, alto, ancho, crearRoperoAzul, "powerUp.wav");
	}
	@Override
	public void visitar(Bro b) {
		if (!eliminado) {
	        eliminado = true;
	     // Sonido
	        reproducirSonido();
	     // Aplicar el efecto del Power-up
	        b.aplicarEfectoVelocidadTemporal(velocidadAgregado, tiempoEfecto);
	     // Sumar puntaje y actualizar la interfaz del juego
	        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
	        miJuego.setPuntaje(b.getPuntaje());
	     // Eliminar el power-up del mapa (desaparece inmediatamente)
	        miNivel.marcarParaEliminar(this);
	        miJuego.eliminarme(this);
	        miJuego.setVelocidad(b.getVelocidad());
	     //La restauración de la velocidad ahora se maneja en el método de actualización del Bro.
	     }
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