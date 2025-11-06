package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaDetenerseADisparar extends EstrategiaDeMovimiento {
 
    private boolean dispare =false;
    
    public void mover(Enemigo enemigo) {
    	enemigo.setVelocidadX(0);
    	enemigo.setVelocidadY(0);
    	if(!dispare) {
			dispare=true;
			if(enemigo.getDireccion()==1) {
        		enemigo.setEstadoVisual(8);
        	}
        	else {
        		enemigo.setEstadoVisual(9);
        	}
		}
    }
    
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
    }

    public void resetearDispare() {
    	dispare=false;
    }
    
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        enemigo.setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
    }
    
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    
}