package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoSaltandoAbajo extends EstadoBasico{
	
    private static final int DISTANCIA_SALTO=50;
    protected Enemigo enemigo;
    
    public EstadoSaltandoAbajo(Enemigo e) {
		enemigo=e;
	}
    
    public void mover() {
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
    public void recibirColisionConBro(Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);    
    }
    
    public void recibirImpactoDeNieve() {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
        if(enemigo.getDireccion()==1) {
			enemigo.getRopero().setEstadoActual(4);
		}
		else {
			enemigo.getRopero().setEstadoActual(5);
		}
    }
    public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    public void setEnemigo(Enemigo e) {
    	enemigo= e;
    }
}
