package Estrategias;

import java.util.Random;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaBasicaDeMovimientoLateral extends EstrategiaDeMovimiento {
    
    private static int VELOCIDAD = 3; 
    @Override
    public void mover(Enemigo  enemigo) {
        int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadInicial());
        int nuevaY = enemigo.getY() + 5;
        enemigo.setY(nuevaY);
        enemigo.setX(nuevaX);
        if (enemigo.getDireccion() == 1) {
            enemigo.setEstadoVisual(6);
        } else {
            enemigo.setEstadoVisual(7);
        }
    }
    
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
    }
    
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
    }


    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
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
    public void chocarConSensor(Enemigo enemigo) {
        if(enemigo.estaEnSuelo()){
            Random randomSalirDePlataforma = new Random();
            int decision = randomSalirDePlataforma.nextInt(100);
            if(decision<=75){
                enemigo.cambiarDireccion();
            }
            if(enemigo.getDireccion()==1) {
                enemigo.setX(enemigo.getX()+1);
            }else{
                 enemigo.setX(enemigo.getX()-1);
            }
            enemigo.setEnSuelo(false);
        }
	}
    
	public void recibirGolpeParedDestructible(ParedDestructible pared, Enemigo e) {
		e.cambiarDireccion();
	}


}