package Personajes;

public class EstrategiaBasicaDeMovimientoLateral extends EstrategiaDeMovimiento {
    
    private static int VELOCIDAD = 3; // Velocidad lenta para movimiento básico
    
    
    private static int direccion = 1; 
    public void recibirGolpePared(Enemigo enemigo) {
        direccion *= -1;
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
		
    }

    @Override
    public void mover(Enemigo  enemigo) {
        int nuevaX = enemigo.getX() + (direccion * VELOCIDAD);
        int nuevaY = enemigo.getY() + 5;
        enemigo.setY(nuevaY);
        
        enemigo.setX(nuevaX);
        
        // Opcional: Actualizar el estado visual (para que la Vista dibuje el sprite correcto)
        if (direccion == 1) {
            enemigo.setEstadoVisual(1);
        } else {
            enemigo.setEstadoVisual(0);
        }
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        EstrategiaSemiCongelado estrategiaSemicongelado=new EstrategiaSemiCongelado();
        enemigo.setEstrategiaDeMovimiento(estrategiaSemicongelado);
    }

}