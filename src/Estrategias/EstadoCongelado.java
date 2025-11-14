package Estrategias;

import Personajes.Bro;
import Personajes.Enemigo;

public class EstadoCongelado extends EstadoBasico {
	
	public EstadoCongelado(Enemigo e) {
		enemigo=e;
		e.darPuntajePorCongelacion();
		enemigo.setEstadoVisual(3);
	}

    public void mover() {}
    
    public void recibirColisionConBro(Bro bro) {
        final int DERECHA = 1;
        final int IZQUIERDA = -1;
        EstadoAvalancha estrategiaAvalancha= new EstadoAvalancha(enemigo);
        if (bro.getX()<enemigo.getX()) {
            estrategiaAvalancha.setDireccion(DERECHA);    
        } else {
            estrategiaAvalancha.setDireccion(IZQUIERDA);
        }  
        enemigo.setEstado(estrategiaAvalancha);
    }
   
	public void chocarConPlataforma() {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
}
