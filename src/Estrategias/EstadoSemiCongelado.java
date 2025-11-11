package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoSemiCongelado extends EstadoBasico {
	
    private static final int MAX_IMPACTOS = 3;
    private int impactosRecibidos=1;
    private int tiempoCongelado=1000;
    private int PRIMER_ESTADO_CONGELACION = 4;
    private int BOLA_DE_NIEVE_ENEMIGO = 3;
    protected Enemigo enemigo;
    
    public EstadoSemiCongelado(Enemigo e) {
		enemigo=e;
	}
    
    public void mover() {
//        int nuevoY = enemigo.getY() ;
//        enemigo.setY(nuevoY);
//        int nuevoX = enemigo.getX() ;
//        enemigo.setX(nuevoX);
//        if(enemigo.getDireccion()==1) {
//        	PRIMER_ESTADO_CONGELACION=4;
//        }
//        else {
//        	PRIMER_ESTADO_CONGELACION = 5;
//        }
        if(impactosRecibidos==1){ 
            enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION);
        }if(impactosRecibidos==2){
            enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION);
            if(impactosRecibidos==3){
                enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION); 
            }
        }else if(impactosRecibidos>=MAX_IMPACTOS){
        	enemigo.setEstadoVisual(BOLA_DE_NIEVE_ENEMIGO);
            enemigo.setEstado(new EstadoCongelado(enemigo));
        }
        tiempoCongelado-=16;
        if(tiempoCongelado<=0){
        	enemigo.setEstado(enemigo.getEstadoOriginal());
            enemigo.setCongelado(false);
            enemigo.mover();
            
        }
    }

    @Override
    public int getClaveVisual() {
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(int dano) {
        impactosRecibidos+=dano;
        tiempoCongelado=+2000;
    }

    @Override
    public void recibirColisionConBro(Bro bro) {}
    
    public void setEnemigo(Enemigo e) {
    	enemigo= e;
    }
    
    public void chocarConPlataforma() {
    	enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    
}