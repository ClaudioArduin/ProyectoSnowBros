package Estrategias;

import Personajes.Bro;
import Personajes.Kamakichi;

public class EstrategiaKamakichi extends EstadoBasico {
	Kamakichi kamakichi;

	private enum Estado { SUBIENDO, BAJANDO, ESPERANDO }
    private Estado estado = Estado.SUBIENDO; 

    private int topY;      // límite superior
    private int bottomY;   // límite inferior

    private boolean disparoHecho = false;
    private int contadorEspera = 0;
    private final int TIEMPO_ESPERA = 60;
    
	public EstrategiaKamakichi(Kamakichi k, int topY, int bottomY) {
		kamakichi = k;
        this.topY = topY;
        this.bottomY = bottomY;
	}
	
    public void mover() {
    	switch (estado) {
        case SUBIENDO:
        	kamakichi.setY(kamakichi.getY() - kamakichi.getVelocidadY());
            if (kamakichi.getY() <= topY) { 
            	kamakichi.setY(topY);
                iniciarEspera(); // pausa y dispara
            }
            break;

        case BAJANDO:
            kamakichi.setY(kamakichi.getY() + kamakichi.getVelocidadY());
            if (kamakichi.getY() >= bottomY) {
                kamakichi.setY(bottomY);
                iniciarEspera(); // pausa y dispara
            }
            break;

        case ESPERANDO:
            contadorEspera++;
            if (!disparoHecho) {
                kamakichi.disparar();       // dispara una vez al comenzar la espera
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
        if (kamakichi.getY() <= topY) {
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
