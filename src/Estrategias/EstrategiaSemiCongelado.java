package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstrategiaSemiCongelado extends EstrategiaDeMovimiento {
    private static final int MAX_IMPACTOS = 3;
    private int impactosRecibidos=1;
    private int tiempoCongelado=1000;
    private int PRIMER_ESTADO_CONGELACION = 4;
    private int SEGUNDO_ESTADO_CONGELACION = 4;
    private int TERCER_ESTADO_CONGELACION = 4;
    private int BOLA_DE_NIEVE_ENEMIGO = 3;
    @Override
    public void mover(Enemigo enemigo) {
        int nuevoY = enemigo.getY() ;
        enemigo.setY(nuevoY);
        int nuevoX = enemigo.getX() ;
        enemigo.setX(nuevoX);
        if(enemigo.getDireccion()==1) {
        	PRIMER_ESTADO_CONGELACION=4;
        }
        else {
        	PRIMER_ESTADO_CONGELACION = 5;
        }
        if(impactosRecibidos==1){ 
            enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION);
        }if(impactosRecibidos==2){
            enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION);
            if(impactosRecibidos==3){
                enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION); 
            }
        }else if(impactosRecibidos>=MAX_IMPACTOS){
        	enemigo.setEstadoVisual(BOLA_DE_NIEVE_ENEMIGO);
            enemigo.setEstrategiaDeMovimiento(new EstrategiaCongelado());
        }
        tiempoCongelado-=20;
        if(tiempoCongelado==3000) {
        	impactosRecibidos=3;
        }
        else if(tiempoCongelado==2000) {
        	impactosRecibidos=2;
        }
        else if(tiempoCongelado==1000) {
        	impactosRecibidos=1;
        }
        else if(tiempoCongelado==0){
        	enemigo.setEstrategiaDeMovimiento(enemigo.getEstrategiaOriginal());
        }
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        impactosRecibidos++;
        tiempoCongelado+=1000;
    }

    @Override
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'recibirColisionConBro'");
    }
    
}