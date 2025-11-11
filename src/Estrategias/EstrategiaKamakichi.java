package Estrategias;

import Personajes.Bro;
import Personajes.Disparador;
import Personajes.Jefe;
import Personajes.Kamakichi;

public class EstrategiaKamakichi extends EstadoBasico {
	Jefe enemigo;
	int vida;

	private enum Estado { SUBIENDO, BAJANDO, ESPERANDO }
    private Estado estado = Estado.SUBIENDO; 

    private int topY;      // límite superior
    private int bottomY;   // límite inferior

    private boolean disparoHecho = false;
    private int contadorEspera = 0;
    private final int TIEMPO_ESPERA = 40;
    
	public EstrategiaKamakichi(Kamakichi k, int topY, int bottomY, int vida) {
		enemigo = k;
        this.topY = topY;
        this.bottomY = bottomY;
        this.vida = vida;
	}
	
    public void mover() {
    	switch (estado) {
        case SUBIENDO:
        	enemigo.setY(enemigo.getY() - enemigo.getVelocidadY());
            if (enemigo.getY() <= topY) { 
            	enemigo.setY(topY);
                iniciarEspera();
            }
            break;

        case BAJANDO:
        	enemigo.setY(enemigo.getY() + enemigo.getVelocidadY());
            if (enemigo.getY() >= bottomY) {
            	enemigo.setY(bottomY);
                iniciarEspera(); 
            }
            break;

        case ESPERANDO:
            contadorEspera++;
            if (!disparoHecho) {
            	enemigo.disparar();       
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
    
    public void recibirImpactoDeNieve() {
    	if(vida<=0) {
    		enemigo.setEstadoVisual(3);
    		enemigo.setEstado(new EstadoCongelado(enemigo));
    	}else vida--;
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
