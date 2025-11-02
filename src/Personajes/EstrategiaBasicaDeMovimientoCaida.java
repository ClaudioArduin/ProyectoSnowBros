package Personajes;

public class EstrategiaBasicaDeMovimientoCaida extends EstrategiaDeMovimiento {
    
    private static final int VELOCIDAD = 15; // Velocidad lenta para movimiento básico
 

    @Override
    public void mover(Enemigo enemigo) {
        int nuevaY = enemigo.getY() + (1 * VELOCIDAD);
        enemigo.setY(nuevaY);
        enemigo.setEstadoVisual(0);
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
		
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        EstrategiaDeMovimiento estrategiaSemicongelado=new EstrategiaSemiCongelado();
        enemigo.setEstrategiaDeMovimiento(estrategiaSemicongelado);

    }
    public void chocarConPlataforma(Enemigo enemigo) {
        EstrategiaBasicaDeMovimientoLateral estrategiaNuevaIzquierdaDerecha = new EstrategiaBasicaDeMovimientoLateral();
        enemigo.setEstrategiaDeMovimiento(estrategiaNuevaIzquierdaDerecha);
    }
}