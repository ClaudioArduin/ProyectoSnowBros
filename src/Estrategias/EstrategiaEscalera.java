package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;
public class EstrategiaEscalera extends EstrategiaDeMovimiento {
    private static final int VELOCIDAD=5;
    
    @Override
    public void mover(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-VELOCIDAD);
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
			enemigo.setEstadoVisual(4);
		}
		else {
			enemigo.setEstadoVisual(5);
		}

    }
    
}
