package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaSaltar extends EstrategiaDeMovimiento {
    private static final int DISTANCIA_SALTO=50;
    private int nuevaY=0; 
    @Override
    public void mover(Enemigo enemigo) {
        
        if(enemigo.estaEnSuelo()==true){
            nuevaY =enemigo.getY()-DISTANCIA_SALTO;
        }
        if (nuevaY>0) {
            
            enemigo.setY(enemigo.getY()-DISTANCIA_SALTO);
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
    public void recibirImpactoDeNieve(Enemigo enemigo) {
        enemigo.setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
        if(enemigo.getDireccion()==1) {
			enemigo.getRopero().setEstadoActual(4);
		}
		else {
			enemigo.getRopero().setEstadoActual(5);
		}
    }
    
}
