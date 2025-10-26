package PowerUps;

import java.util.Timer;
import java.util.TimerTask;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.Personaje;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Azul extends PowerUp {
	protected int velocidadAgregado = 7;
	public Azul(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
	}
	@Override
	public void afectar(Bro b) {
		if (!eliminado) {
	        eliminado = true;

	        // Guardar velocidad actual ANTES de modificarla
	        final int velocidadOriginal = b.getVelocidad(); // ← usamos 'final' para que sea accesible dentro del TimerTask

	        // Aplicar efecto temporal
	        b.aumentarVelocidad(velocidadAgregado); // sube a 15
	        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
	        miJuego.setVelocidad(b.getVelocidad());
	        miJuego.setPuntaje(b.getPuntaje());

	        // Eliminar el power-up del mapa
	        miNivel.marcarParaEliminar(this);
	        miJuego.eliminarme(this);

	        // Restaurar velocidad original después de tiempoEfecto
	        Timer timer = new Timer();
	        timer.schedule(new TimerTask() {
	            @Override
	            public void run() {
	                b.disminuirVelocidad(velocidadOriginal); // vuelve a la velocidad que tenía antes de agarrar el power-up
	                miJuego.setVelocidad(b.getVelocidad());
	            }
	        }, tiempoEfecto);
	    }
	}

	@Override
	public void afectar(TrollAmarillo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(TrollRojo b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(RanaDeFuego b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void afectar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

}