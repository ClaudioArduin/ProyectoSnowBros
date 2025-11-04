package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaCongelado extends EstrategiaDeMovimiento {

    @Override
    public void mover(Enemigo enemigo) {
    	enemigo.setY(enemigo.getY() + (1 * enemigo.getVelocidadY()));
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
    public void recibirColisionConBro(Enemigo enemigo,Bro bro) {
        final int DERECHA = 1;
        final int IZQUIERDA = -1;
        EstrategiaAvalancha estrategiaAvalancha= new EstrategiaAvalancha();
        //capturo direccion
        if (bro.getX()<enemigo.getX()) {
            estrategiaAvalancha.setDireccion(DERECHA);    
        } else {
            estrategiaAvalancha.setDireccion(IZQUIERDA);
        }   
        enemigo.setEstrategiaDeMovimiento(estrategiaAvalancha);
    }

   

    
}
