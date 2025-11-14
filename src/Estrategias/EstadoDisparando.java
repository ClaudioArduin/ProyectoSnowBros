package Estrategias;

import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Disparador;

public class EstadoDisparando extends EstadoBasico {
 
    private boolean estaMoviendo = true;
    private int contadorCiclos = 0;
    private static final int CICLOS_PARA_MOVER = 150; 
    private static final int CICLOS_PARA_DISPARAR = 50;
    protected Disparador enemigo;
    
    public EstadoDisparando(Disparador e) {
        enemigo=e;
	}
    
    

    public void mover() {
        contadorCiclos++; 
        
        if (estaMoviendo) {
            
            int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadX());
            int nuevaY = enemigo.getY() + 5;
            enemigo.setY(nuevaY);
            enemigo.setX(nuevaX);
            
            if (enemigo.getDireccion() == 1) {
                enemigo.setEstadoVisual(6);
            } else {
                enemigo.setEstadoVisual(7);
            }
            if (contadorCiclos >= CICLOS_PARA_MOVER && enemigo.estaEnSuelo()) {
                if(enemigo.getDireccion()==1) {
                    enemigo.setEstadoVisual(8);
                }
                else {
                		enemigo.setEstadoVisual(9);
                	}
                    estaMoviendo = false;
                    contadorCiclos = 0; 
                }
                
            } else {
                
                if (contadorCiclos >= CICLOS_PARA_DISPARAR) {
                    boolean auxUnDisparo=true;
                    if (auxUnDisparo) {
                    auxUnDisparo=false;
                    enemigo.disparar();
                }
                
                estaMoviendo = true;
                contadorCiclos = 0;
            }
        }
    }
    public void recibirGolpePared() {
        enemigo.cambiarDireccion();
    }
    
	public void recibirGolpeParedDestructible(ParedDestructible pared) {
		enemigo.cambiarDireccion();
	}


    public void chocarConEscalera(Escalera escalera){
        int distanciaASubir=enemigo.getY()-escalera.getY()+enemigo.getAlto();
        EstadoEscalera estadoEscalera=new EstadoEscalera(enemigo);
		estadoEscalera.setCiclos(distanciaASubir);
		enemigo.setEstado(estadoEscalera);
    }

    public void recibirImpactoDeNieve(int danio) {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
    }
    
    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
        if(estaMoviendo) {
        	if(enemigo.getDireccion()==1) {
        		enemigo.setEstadoVisual(1);
        	}
        	else {
        		enemigo.setEstadoVisual(2);
        	}
        }
    }
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
	}
	
}