package PowerUps;

import java.util.Timer;
import java.util.TimerTask;

import Fabricas.Ropero;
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
	public void visitar(Bro b) {
		if (!eliminado) {
	        eliminado = true;
	        // Aplicar efecto temporal
	        b.aumentarDanio(100); // sube a 300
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
	                b.disminuirDanio(100); // vuelve a el daño que tenía antes de agarrar el power-up
	            }
	        }, tiempoEfecto);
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
