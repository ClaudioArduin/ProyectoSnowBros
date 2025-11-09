package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;
public class EstadoEscalera extends EstadoBasico {
    private static final int VELOCIDAD=5;
    protected Enemigo enemigo;
    protected int contadorCiclos;
    
    public EstadoEscalera(Enemigo e) {
    	enemigo=e;
    }
    
    @Override
    public void mover() {
        if(contadorCiclos>0){
            contadorCiclos--;
            enemigo.setY(enemigo.getY()-VELOCIDAD);
        }else{
            enemigo.setEstado(enemigo.getEstadoOriginal());
        }
    }

    public void setCiclos(int distanciaASubir){
        contadorCiclos=(int) Math.ceil((double) distanciaASubir / VELOCIDAD);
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
			enemigo.setEstadoVisual(4);
		}
		else {
			enemigo.setEstadoVisual(5);
		}

    }
    

	@Override
	public void chocarConPlataforma() {
		// TODO Auto-generated method stub
		
	}
}
