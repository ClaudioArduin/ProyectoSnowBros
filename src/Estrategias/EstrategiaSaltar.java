package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaSaltar extends EstrategiaDeMovimiento {
    private static final int DISTANCIA_SALTO=100;
    private int nuevaY=0; 
    @Override
    public void mover(Enemigo enemigo) {
        System.out.println(enemigo.estaEnSuelo());
        if(enemigo.estaEnSuelo()==true){
            nuevaY =enemigo.getY()-DISTANCIA_SALTO;
        }
        if (nuevaY>0) {
            System.out.println("hola");
            enemigo.setY(enemigo.getY()-enemigo.getVelocidadY());
        }
        
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    @Override
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
         bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
    }
    
}
