package Estrategias;

import java.util.Random;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoSaltoAleatorio extends EstadoBasico {
     
    private static final int VELOCIDAD_SAlTO = 4; 
    private static final int DISTANCIA_SALTO = 100; 
    private static final int LIMITE_SUPERIOR_PANTALLA = 0; 
    private static final int LIMITE_INFERIOR_PANTALLA = 600;
    
    private boolean estaMoviendoVertical = false;
    private int yDestino;
    
    protected Enemigo enemigo;

    private Random random = new Random();
    private int contadorCambio = 0; // Para evitar cambios en cada frame
    
    public EstadoSaltoAleatorio(Enemigo e) {
<<<<<<< HEAD
    	enemigo = e;
=======
    	enemigo=e;
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
    }
    
    public void mover() {

        contadorCambio++;
        
        if (estaMoviendoVertical) {
            if (enemigo.getY() < yDestino  ) {
                enemigo.setY(enemigo.getY() + VELOCIDAD_SAlTO);
            } else {
                enemigo.setY(enemigo.getY() - VELOCIDAD_SAlTO);
            }
            if(yDestino==enemigo.getY()) {
            	finalizarMovimientoVertical();
            	contadorCambio=0;
            }
        }else {//Horizontal
            if (random.nextInt(200) < 1) { 
                iniciarMovimientoVertical();
            }
            if(contadorCambio > 50 && random.nextInt(100) < 2) { 
            enemigo.cambiarDireccion();
            contadorCambio = 0;
            }
            int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadInicial());
            int nuevaY = enemigo.getY() + 5;
            enemigo.setY(nuevaY);
            enemigo.setX(nuevaX);
        }
    }
    private void iniciarMovimientoVertical() {
    	enemigo.setEnSuelo(false);
        estaMoviendoVertical = true; 
        // El Troll ignora colisiones de plataformas mientras se mueve en Y
        // Decide si sube o baja
        int direccionY = random.nextBoolean() ? 1 : -1; // 1=Abajo, -1=Arriba
        int proxYDestino = enemigo.getY() + (direccionY * DISTANCIA_SALTO);
        if(proxYDestino<LIMITE_INFERIOR_PANTALLA&&proxYDestino>LIMITE_SUPERIOR_PANTALLA){ 
            this.yDestino=proxYDestino;
        }
    }
    private void finalizarMovimientoVertical() {
        estaMoviendoVertical = false;
        enemigo.setVelocidadX(enemigo.getVelocidadInicial());
        // Vuelve a colisionar con plataformas 
    }
    
    public void recibirGolpePared() {
        enemigo.cambiarDireccion();
        contadorCambio = 0;
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
        bro.setX(0);
        bro.setY(0);
        
    }

    public void recibirImpactoDeNieve() {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
    }

    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
        	if(enemigo.getDireccion()==1) {
        		enemigo.setEstadoVisual(1);
        	}
        	else {
        		enemigo.setEstadoVisual(2);
        	}
    }
    
    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
    
    public void setEnemigo(Enemigo e) {
    	enemigo = e;
    }
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
	}
}
