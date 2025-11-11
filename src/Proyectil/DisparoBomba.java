package Proyectil;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoBomba extends Proyectil{
	
    private float vx = 3;
    private float vy = 3;
    private static final float GRAVEDAD = 0.4f;
    private boolean enSuelo = false;
	
	public DisparoBomba(int x, int y, int ancho, int alto, Ropero ropero, int direccion, float vx, float vy) {
		super(x, y, ancho, alto, ropero, direccion);
		this.vx = vx;
		this.vy = vy;
	}

	@Override
	public void mover() {
		 if (!enSuelo) {
	            // Movimiento parabólico
	            x += vx;
	            y += vy;
	            vy += GRAVEDAD;

	            // Si toca el suelo, se detiene o explota
	            if (y >= 700) { // ejemplo: el piso está en y = 700
	                y = 700;
	                enSuelo = true;
	                miJuego.eliminarme(this);;
	            }
	        }
	}

	@Override
	public void notificarObserver() {}

	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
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
	public void visitar(Moghera moghera) {
		
	}
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}

}
