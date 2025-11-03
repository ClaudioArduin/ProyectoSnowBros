package Personajes;

public class EstrategiaBasicaDeMovimientoCaida extends EstrategiaDeMovimiento {
 

    @Override
    public void mover(Enemigo enemigo) {
        enemigo.setY(enemigo.getY() + (1 * enemigo.getVelocidadY()));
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
        enemigo.setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());

    }
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setEstrategiaDeMovimiento(new EstrategiaBasicaDeMovimientoLateral());
    }
}