package Estrategias;

import java.util.Random;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoFlotante extends EstadoBasico {
    private Random random = new Random();
    private int contadorMovimiento = 0;
    private static final int TIEMPO_PARA_NUEVO_MOVIMIENTO = 60;
    private static final int LIMITE_SUPERIOR_PANTALLA = 0;
    private static final int LIMITE_INFERIOR_PANTALLA = 600;
	private static final int CAMINANDO_IZQUIERDA = 1;
    private static final int CAMINANDO_DERECHA = 2;
    protected Enemigo enemigo;

    private int dirX = 0;
    private int dirY = 0;
    
    public void mover() {
        contadorMovimiento++;
        if (contadorMovimiento >= TIEMPO_PARA_NUEVO_MOVIMIENTO) {
            dirX = random.nextInt(3) - 1; // -1, 0, o 1
            dirY = random.nextInt(3) - 1; // -1, 0, o 1
            contadorMovimiento = 0;
        }
        enemigo.setEstadoVisual((dirX<1)?CAMINANDO_DERECHA : CAMINANDO_IZQUIERDA);
        int proxY=enemigo.getY() + dirY * 1;
        if(proxY<LIMITE_INFERIOR_PANTALLA&&proxY>LIMITE_SUPERIOR_PANTALLA){
            enemigo.setY(proxY);
        }
        enemigo.setX(enemigo.getX() + dirX * 1);
    }

    @Override
    public void recibirImpactoDeNieve() {
        /*int contadorTiempoStunt=60;
        if (contadorTiempoStunt>0){
            contadorTiempoStunt--;
        }*/
    }

    @Override
    public void recibirColisionConBro(Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
    }

    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
    
    public void recibirGolpePared() {
        enemigo.cambiarDireccion();
    }
    
    public void setEnemigo(Enemigo e) {
    	enemigo=e;
    }
   
    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    
}
