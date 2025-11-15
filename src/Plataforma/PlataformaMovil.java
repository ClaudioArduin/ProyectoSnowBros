package Plataforma;

import Fabricas.Ropero;
import Juego.Movible;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class PlataformaMovil extends Plataforma implements Movible {

	private int velocidad = 2;     // velocidad de movimiento
    private int direccion = 1;     // 1 = derecha, -1 = izquierda
    private int limiteIzquierdo;   // coordenada mínima X
    private int limiteDerecho;     // coordenada máxima X
    protected int puntaje;

    public PlataformaMovil(int x, int y, int ancho, int alto, Ropero ropero, int limiteIzq, int limiteDer) {
        super(x, y, alto, ancho, ropero);
        this.limiteIzquierdo = limiteIzq;
        this.limiteDerecho = limiteDer;
        puntaje = 200;
    }

    public void mover() {
        // Mueve la plataforma
        x += direccion * velocidad;

        // Cambia de dirección al llegar a los límites
        if (x <= limiteIzquierdo) {
            x = limiteIzquierdo;
            direccion = 1;
        } else if (x + ancho >= limiteDerecho) {
            x = limiteDerecho - ancho;
            direccion = -1;
        }
    }


    @Override
    public void visitar(Bro b) {
        if (b.getVelocidadY() >= 0) {
            b.setEnSuelo(true);
            b.setX(b.getX() + direccion * velocidad);
            if(!b.getEnSueloEspecial()) {
            	b.aumentarPuntaje(puntaje);
            	b.setEnSueloEspecial(true);
            }
        }
    }

    @Override
    public void visitar(TrollAmarillo b) {
        b.setChocarConPlataforma();
    }

    @Override
    public void visitar(TrollRojo b) {
        b.setChocarConPlataforma();
    }

    @Override
    public void visitar(Calabaza b) {}

    @Override
    public void visitar(RanaDeFuego b) {
        b.setChocarConPlataforma();
    }

    @Override
    public void visitar(Fantasma b) {}

	@Override
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}

}
