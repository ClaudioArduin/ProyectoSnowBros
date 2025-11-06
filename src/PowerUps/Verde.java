package PowerUps;

import Fabricas.Ropero;

import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Enemigo;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Verde extends PowerUp{

	public Verde(int x, int y, int alto, int ancho, Ropero ropero,String archivoSonido) {
		super(x, y, alto, ancho, ropero,"powerUp.wav");
	}

	@Override
	public void visitar(Bro b) {
		// TODO Auto-generated method stub
		/*if(!eliminado) { //para que el power up afecte una sola vez
			b.setPuntaje(b.getPuntaje()+this.getPuntaje());
			miNivel.marcarParaEliminar(this);
			miJuego.eliminarme(this);
			miJuego.setPuntaje(b.getPuntaje());
			eliminado=true;
			for(Enemigo e: miNivel.getMisEnemigos()) {
				e.detenerTemporalmente(tiempoEfecto);
			}
		}*/
		 if (!eliminado) {
		        eliminado = true;
		        for (Enemigo e : miNivel.getMisEnemigos()) {
		            e.detenerTemporalmente(tiempoEfecto); 
		        }
		        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
		        miJuego.setPuntaje(b.getPuntaje());
		        miNivel.marcarParaEliminar(this);
		        miJuego.eliminarme(this);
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
