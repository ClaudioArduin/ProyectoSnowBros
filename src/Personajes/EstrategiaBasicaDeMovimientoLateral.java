package Personajes;

public class EstrategiaBasicaDeMovimientoLateral extends EstrategiaDeMovimiento {
    
    private static int VELOCIDAD = 10; // Velocidad lenta para movimiento básico
    
    
    private static int direccion = 1; 
    public void cambiarDireccion() {
        direccion *= -1;
    }

    @Override
    public void mover(Personaje contexto) {
        int nuevaX = contexto.getX() + (direccion * VELOCIDAD);
        int nuevaY = contexto.getY() +10;
        contexto.setY(nuevaY);
        
        contexto.setX(nuevaX);
        
        // Opcional: Actualizar el estado visual (para que la Vista dibuje el sprite correcto)
        if (direccion == 1) {
            contexto.setEstadoVisual(1);
        } else {
            contexto.setEstadoVisual(0);
        }
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
}