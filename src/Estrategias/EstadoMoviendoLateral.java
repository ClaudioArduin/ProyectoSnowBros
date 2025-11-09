package Estrategias;

import java.util.Random;

import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoMoviendoLateral extends EstadoBasico {
    
	protected Enemigo enemigo;
	
	public EstadoMoviendoLateral(Enemigo e) {
		enemigo=e;
	}
	
    public void mover() {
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
    
    public void recibirGolpePared() {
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

    public void recibirImpactoDeNieve() {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
        if(enemigo.getDireccion()==1) {
			enemigo.setEstadoVisual(4);
		}
		else {
			enemigo.setEstadoVisual(5);
		}

    }
    
    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
        if(enemigo.getDireccion()==1) {
			enemigo.getRopero().setEstadoActual(1);
		}
		else {
			enemigo.getRopero().setEstadoActual(2);
		}
    }

    public void chocarConEscalera(Escalera escalera){
        int distanciaASubir=enemigo.getY()-escalera.getY()+enemigo.getAlto();
        EstadoEscalera estadoEscalera=new EstadoEscalera(enemigo);
		estadoEscalera.setCiclos(distanciaASubir);
		enemigo.setEstado(estadoEscalera);
    }
    
    public void chocarConSensor() {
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
    
    public void setEnemigo(Enemigo e) {
    	enemigo= e;
    }
    
	public void recibirGolpeParedDestructible(ParedDestructible pared) {
		enemigo.cambiarDireccion();
	}

	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
	}
}