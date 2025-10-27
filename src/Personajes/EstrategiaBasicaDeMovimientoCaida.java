package Personajes;

public class EstrategiaBasicaDeMovimientoCaida extends EstrategiaDeMovimiento {
    
    private static final int VELOCIDAD = 15; // Velocidad lenta para movimiento básico
 

    @Override
    public void mover(Personaje contexto) {
        int nuevaY = contexto.getY() + (1 * VELOCIDAD);
        contexto.setY(nuevaY);
        contexto.setEstadoVisual(0);
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    @Override
    public void cambiarDireccion() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccion'");
    }
}