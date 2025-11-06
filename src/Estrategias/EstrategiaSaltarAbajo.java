package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaSaltarAbajo extends EstrategiaDeMovimiento{
	
    private static final int DISTANCIA_SALTO=50;
    
    @Override
    public void mover(Enemigo enemigo) {
        int nuevaX =enemigo.getX()+DISTANCIA_SALTO;
        if (nuevaX<600) {
            while (nuevaX<enemigo.getX()) {
                enemigo.setY(enemigo.getX()-DISTANCIA_SALTO);
            }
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
