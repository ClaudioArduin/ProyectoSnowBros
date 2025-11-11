package Estrategias;

import Personajes.Bro;
import Personajes.Jefe;
import Personajes.Kamakichi;

public class EstrategiaKamakichi extends EstadoBasico {
<<<<<<< HEAD
	protected Jefe enemigo;
	protected int vida;
=======
    private Jefe enemigo;
    private int vida;
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git

    private enum Estado { SUBIENDO, BAJANDO, ESPERANDO }
    private Estado estado = Estado.SUBIENDO;

    private int topY;
    private int bottomY;

    private boolean disparoHecho = false;
    private int contadorEspera = 0;

   
    private int TIEMPO_ESPERA = 40;       
    private final int MIN_TIEMPO_ESPERA = 8;  
    private final int INTERVALO_AUMENTO = 300; 
    private final int REDUCCION_TIEMPO = 5;

    private int tiempoTotal = 0; 

    public EstrategiaKamakichi(Kamakichi k, int topY, int bottomY, int vida) {
        this.enemigo = k;
        this.topY = topY;
        this.bottomY = bottomY;
        this.vida = vida;
    }

    public void mover() { 
        tiempoTotal++;

        if (tiempoTotal % INTERVALO_AUMENTO == 0 && TIEMPO_ESPERA > MIN_TIEMPO_ESPERA) { TIEMPO_ESPERA -= REDUCCION_TIEMPO; }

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
                    terminarEspera();
                }
                break;
        }
    }

    private void iniciarEspera() {
        estado = Estado.ESPERANDO;
        contadorEspera = 0;
        disparoHecho = false;
    }

    private void terminarEspera() {
        if (enemigo.getY() <= topY) {
            estado = Estado.BAJANDO;
        } else {
            estado = Estado.SUBIENDO;
        }
    }

    public void recibirImpactoDeNieve(int danio) {
        vida-=danio;
        if (vida <= 0) {
            enemigo.setEstadoVisual(3);
            enemigo.setEstado(new EstadoCongelado(enemigo));
        }
    }
<<<<<<< HEAD
 
	
=======
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git

    @Override
    public int getClaveVisual() {
        return 0;
    }

    @Override
    public void recibirColisionConBro(Bro bro) {
        bro.disminuirVida();
    }

    @Override
    public void chocarConPlataforma() {}
}