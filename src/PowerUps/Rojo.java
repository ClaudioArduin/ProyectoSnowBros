package PowerUps;

import java.util.Timer;
import java.util.TimerTask;

import Fabricas.Ropero;
import Juego.Colisionador;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class Rojo extends PowerUp{

	public Rojo(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void afectar(Bro b) {
		if (!eliminado) {
	        eliminado = true;

	        // Guardar daño actual ANTES de modificarla
	        final int danioOriginal = b.getDanio(); // ← usamos 'final' para que sea accesible dentro del TimerTask

	        // Aplicar efecto temporal
	        b.setDanio(100); // sube a 300
	        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
	        miJuego.setPuntaje(b.getPuntaje());

	        // Eliminar el power-up del mapa
	        miNivel.marcarParaEliminar(this);
	        miJuego.eliminarme(this);

	        // Restaurar daño original después de tiempoEfecto
	        Timer timer = new Timer();
	        timer.schedule(new TimerTask() {
	            @Override
	            public void run() {
	                b.disminuirVelocidad(danioOriginal); // vuelve a el daño que tenía antes de agarrar el power-up
	            }
	        }, tiempoEfecto);
	    }
	}

	@Override
	public void afectar(TrollAmarillo b) {}

	@Override
	public void afectar(TrollRojo b) {}

	@Override
	public void afectar(Calabaza b) {}

	@Override
	public void afectar(RanaDeFuego b) {}

	@Override
	public void afectar(Fantasma b) {}

	@Override
	public void afectar(Jefe b) {}
	
}
