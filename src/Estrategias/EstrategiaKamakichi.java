package Estrategias;

import Personajes.Bro;
import Personajes.Disparador;
import Personajes.Kamakichi;

public class EstrategiaKamakichi extends EstadoBasico {
	Disparador enemigo;

	private enum Estado { SUBIENDO, BAJANDO, ESPERANDO }
    private Estado estado = Estado.SUBIENDO; 

    private int topY;      // límite superior
    private int bottomY;   // límite inferior

    private boolean disparoHecho = false;
    private int contadorEspera = 0;
    private final int TIEMPO_ESPERA = 60;
    
	public EstrategiaKamakichi(Kamakichi k, int topY, int bottomY) {
		enemigo = k;
        this.topY = topY;
        this.bottomY = bottomY;
	}
	
    public void mover() {
    	switch (estado) {
        case SUBIENDO:
        	enemigo.setY(enemigo.getY() - enemigo.getVelocidadY());
            if (enemigo.getY() <= topY) { 
            	enemigo.setY(topY);
                iniciarEspera(); // pausa y dispara
            }
            break;

        case BAJANDO:
        	enemigo.setY(enemigo.getY() + enemigo.getVelocidadY());
            if (enemigo.getY() >= bottomY) {
            	enemigo.setY(bottomY);
                iniciarEspera(); // pausa y dispara
            }
            break;

        case ESPERANDO:
            contadorEspera++;
            if (!disparoHecho) {
            	enemigo.disparar();       // dispara una vez al comenzar la espera
                disparoHecho = true;
            }
            if (contadorEspera >= TIEMPO_ESPERA) {
                terminarEspera(); // vuelve a moverse
            }
            break;
    	}
    }
    
    private void iniciarEspera() {
        estado = Estado.ESPERANDO;
        contadorEspera = 0;
        disparoHecho = false;
        // podés poner una animación de "detenido" o sonido acá
    }

    private void terminarEspera() {
        // Cambiar dirección después de esperar
        if (enemigo.getY() <= topY) {
            estado = Estado.BAJANDO;
        } else {
            estado = Estado.SUBIENDO;
        }
    }

	@Override
	public int getClaveVisual() {
		return 0;
	}

	@Override
	public void recibirColisionConBro(Bro bro) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void chocarConPlataforma() {}

}
