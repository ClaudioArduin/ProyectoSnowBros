package Estrategias;

import java.util.Random;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaCalabaza extends EstrategiaDeMovimiento {
    private Random random = new Random();
    private int contadorMovimiento = 0;
    private int contadorSpawn = 0;
    private static final int TIEMPO_PARA_NUEVO_MOVIMIENTO = 60;
    private static final int TIEMPO_PARA_SPAWN = 300;
    private static final int LIMITE_SUPERIOR_PANTALLA = 0;
    private static final int LIMITE_INFERIOR_PANTALLA = 600;
	private static final int CAMINANDO_IZQUIERDA = 1;
    private static final int CAMINANDO_DERECHA = 2;

    private int dirX = 0;
    private int dirY = 0;
    @Override
    
    public void mover(Enemigo enemigo) {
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
        contadorSpawn++;
        if (contadorSpawn >= TIEMPO_PARA_SPAWN) {
            //enemigo.generarFantasma();
            contadorSpawn = 0;
        }
    }

    @Override
    public void recibirImpactoDeNieve(Enemigo enemigo) {
        /*int contadorTiempoStunt=60;
        if (contadorTiempoStunt>0){
            contadorTiempoStunt--;
        }*/
    }

    @Override
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
    }

    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
    
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
    }

   
}
