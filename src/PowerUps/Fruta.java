package PowerUps;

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

public class Fruta extends PowerUp{
	protected int puntajeFruta=500;
	public Fruta(int x, int y, int alto, int ancho, Ropero ropero) {
		super(x, y, alto, ancho, ropero);
		// TODO Auto-generated constructor stub
	}
	public int getPuntajeFruta() {return puntajeFruta;}
	@Override
	public void afectar(Bro b) {
		// TODO Auto-generated method stub
<<<<<<< HEAD
		b.setPuntaje(b.getPuntaje()+puntaje+puntajeFruta);
		miNivel.marcarParaEliminar((ElementoJuego) this);
=======
		b.setPuntaje(b.getPuntaje()+this.getPuntaje()+this.getPuntajeFruta());
		miNivel.agregarAListaParaEliminarElementos(this);
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		miJuego.eliminarme(this);
		miJuego.setPuntaje(b.getPuntaje());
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
