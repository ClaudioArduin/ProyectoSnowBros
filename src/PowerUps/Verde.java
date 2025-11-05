package PowerUps;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Enemigo;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

//Detiene temporalmente a todos los enemigos en pantalla. Se genera al azar al eliminar
//enemigos o al completar un nivel. El jugador al colisionar con él recibe el efecto
//temporal. Desaparece después de un tiempo en pantalla si no se recoge.
public class Verde extends PowerUp{

	public Verde(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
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

		        // Aplicar el efecto: congelar enemigos temporalmente
		        for (Enemigo e : miNivel.getMisEnemigos()) {
		            e.detenerTemporalmente(tiempoEfecto); // ahora cada enemigo controla su tiempo
		        }

		        // Sumar puntaje y actualizar interfaz
		        b.setPuntaje(b.getPuntaje() + this.getPuntaje());
		        miJuego.setPuntaje(b.getPuntaje());

		        // Eliminar el power-up del mapa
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
