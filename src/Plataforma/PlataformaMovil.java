package Plataforma;

import Fabricas.Ropero;
import Juego.Movible;
import Personajes.Bro;
import Personajes.Calabaza;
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


public class PlataformaMovil extends Plataforma implements Movible {

	private int velocidad = 2;     // velocidad de movimiento
    private int direccion = 1;     // 1 = derecha, -1 = izquierda
    private int limiteIzquierdo;   // coordenada mínima X
    private int limiteDerecho;     // coordenada máxima X

    public PlataformaMovil(int x, int y, int ancho, int alto, Ropero ropero, int limiteIzq, int limiteDer) {
        super(x, y, alto, ancho, ropero);
        this.limiteIzquierdo = limiteIzq;
        this.limiteDerecho = limiteDer;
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
<<<<<<< HEAD
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		// TODO Auto-generated method stub
		
	}

}
