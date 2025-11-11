package Estrategias;

import java.util.Random;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoSaltoAleatorio extends EstadoBasico {
     
    protected int VELOCIDAD_SALTO = 5; 
    protected int DISTANCIA_SALTO = 90; 
    protected static final int LIMITE_SUPERIOR_PANTALLA = 0; 
    protected static final int LIMITE_INFERIOR_PANTALLA = 600;
    
    protected boolean estaMoviendoVertical = false;
    protected int yDestino;
    
    protected Enemigo enemigo;

    protected Random random = new Random();
    protected int contadorCambio = 0; // Para evitar cambios en cada frame
    
    public EstadoSaltoAleatorio(Enemigo e, int velocidadSalto, int distanciaSalto) {
    	enemigo=e;
    	VELOCIDAD_SALTO=velocidadSalto;
    	DISTANCIA_SALTO=distanciaSalto;
    }
    
    public void mover() {

        contadorCambio++;
        
        if (estaMoviendoVertical) {
            if (enemigo.getY() < yDestino  ) {
                enemigo.setY(enemigo.getY() + VELOCIDAD_SALTO);
            } 
            else {
                enemigo.setY(enemigo.getY() - VELOCIDAD_SALTO);
            }
            if(yDestino==enemigo.getY()) {
            	finalizarMovimientoVertical();
            	contadorCambio=0;
            }
        }else {//Horizontal
            if (random.nextInt(200) < 1) { 
                iniciarMovimientoVertical();
            }
            if(contadorCambio > 50 && random.nextInt(100) < 50) { 
            enemigo.cambiarDireccion();
            contadorCambio = 0;
            }
            int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadInicial());
            int nuevaY = enemigo.getY() + 5;
            enemigo.setY(nuevaY);
            enemigo.setX(nuevaX);
        }
    }
    protected void iniciarMovimientoVertical() {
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
    protected void finalizarMovimientoVertical() {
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
    }

    public void recibirImpactoDeNieve(int danio) {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
    }

    public void chocarConPlataforma() {
        if(!estaMoviendoVertical){
            enemigo.setY(enemigo.getY()-5);
            enemigo.setEnSuelo(true);
                if(enemigo.getDireccion()==1) {
                    enemigo.setEstadoVisual(1);
                }
                else {
                    enemigo.setEstadoVisual(2);
                }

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
