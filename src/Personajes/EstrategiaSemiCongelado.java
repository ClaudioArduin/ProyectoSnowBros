package Personajes;

public class EstrategiaSemiCongelado extends EstrategiaDeMovimiento {
    private static final int MAX_IMPACTOS = 3;
    private int impactosRecibidos=1;
    private static final int PRIMER_ESTADO_CONGELACION = 1;
    private static final int SEGUNDO_ESTADO_CONGELACION = 1;
    private static final int BOLA_DE_NIEVE_ENEMIGO = 1;
    @Override
    public void mover(Enemigo enemigo) {
        int nuevoY = enemigo.getY() ;
        enemigo.setY(nuevoY);
        int nuevoX = enemigo.getX() ;
        enemigo.setX(nuevoX);
        
        if(impactosRecibidos==1){
            enemigo.setEstadoVisual(PRIMER_ESTADO_CONGELACION);
        }if(impactosRecibidos==2){
            enemigo.setEstadoVisual(SEGUNDO_ESTADO_CONGELACION);
        }else if(impactosRecibidos>=MAX_IMPACTOS){
            EstrategiaCongelado estadoCongelado = new EstrategiaCongelado();
            enemigo.setEstrategiaDeMovimiento(estadoCongelado);
            enemigo.setEstadoVisual(BOLA_DE_NIEVE_ENEMIGO);
        }
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        impactosRecibidos++;
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        System.out.println("Enemigo semi congelado choca con Bro, no pasa nada.");
    }

}
