package PowerUps;

import Fabricas.Ropero;

import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Enemigo;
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

public class Verde extends PowerUp{

	public Verde(int x, int y, int alto, int ancho, Ropero ropero,String archivoSonido, int p) {
		super(x, y, alto, ancho, ropero,"powerUp.wav", p);
	}

	@Override
	public void visitar(Bro b) {
		// TODO Auto-generated method stub
			    reproducirSonido();
		        for (Enemigo e : miNivel.getMisEnemigos()) {
		            e.detenerTemporalmente(tiempoEfecto); 
		        }
		        b.aumentarPuntaje(this.getPuntaje());
		        miJuego.setPuntaje(b.getPuntaje());
		        miNivel.marcarParaEliminar(this);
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}

=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git

}
