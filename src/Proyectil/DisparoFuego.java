package Proyectil;

import Fabricas.Ropero;
import Juego.ElementoJuego;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class DisparoFuego extends Proyectil{
	
	protected float velocidadY;
    public DisparoFuego(int x, int y, int ancho, int alto, Ropero ropero, int direccion, float velocidadY, int t) {
        super(x, y, ancho, alto, ropero, direccion);
        this.velocidadY = velocidadY;
        this.tiempoDeVida = t;
        this.velocidad = 8 * direccion; // velocidad horizontal
        miEstilo.setEstadoActual((direccion == 1) ? 0 : 1);
    }

    public void mover() {
        // Movimiento diagonal o recto
        x += velocidad;
        y += velocidadY;

        tiempoDeVida -= 20;
        if (tiempoDeVida <= 0) {
            miNivel.marcarParaEliminar(this);
            miJuego.eliminarme(this);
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
	public void visitar(Kamakichi kamakichi) {}
	@Override
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}


	
}
