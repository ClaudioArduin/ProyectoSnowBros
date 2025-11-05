package Estrategias;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaBasicaDeMovimientoLateral extends EstrategiaDeMovimiento {
    
    private static int VELOCIDAD = 3; // Velocidad lenta para movimiento básico
    
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
		
    }

    @Override
    public void mover(Enemigo  enemigo) {
        int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadInicial());
        int nuevaY = enemigo.getY() + 5;
        enemigo.setY(nuevaY);
        
        enemigo.setX(nuevaX);
        
        // Opcional: Actualizar el estado visual (para que la Vista dibuje el sprite correcto)
        if (enemigo.getDireccion() == 1) {
            enemigo.setEstadoVisual(6);
        } else {
            enemigo.setEstadoVisual(7);
        }
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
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
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
        if(enemigo.getDireccion()==1) {
			enemigo.getRopero().setEstadoActual(1);
		}
		else {
			enemigo.getRopero().setEstadoActual(2);
		}
    }
	public void recibirGolpeParedDestructible(ParedDestructible pared, Enemigo e) {
		e.cambiarDireccion();
		
	}


}