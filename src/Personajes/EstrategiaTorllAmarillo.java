package Personajes;

import java.util.Random;

public class EstrategiaTorllAmarillo extends EstrategiaDeMovimiento {
     
    private static final int VELOCIDAD = 4;
    private static final int VELOCIDAD_SAlTO = 4; 
    private static final int DISTANCIA_SALTO = 150; 
    
    private static final int LIMITE_SUPERIOR_PANTALLA = 0;   // Borde superior
    private static final int LIMITE_INFERIOR_PANTALLA = 600;
    
    private boolean estaMoviendoVertical = false;
    private int yDestino;

    private Random random = new Random();
    private int contadorCambio = 0; // Para evitar cambios en cada frame
    
    @Override
    public void mover(Enemigo enemigo) {

        contadorCambio++;
        
        if (estaMoviendoVertical) {
            // Moverse hacia el destino vertical
            if (enemigo.getY() < yDestino  ) {
                enemigo.setY(enemigo.getY() + VELOCIDAD_SAlTO);
                // Si se pasó, ajusta
                if (enemigo.getY() >= yDestino) {
                    finalizarMovimientoVertical((TrollAmarillo)enemigo);
                }
            } else {
                enemigo.setY(enemigo.getY() - VELOCIDAD_SAlTO);
                // Si se pasó, ajusta
                if (enemigo.getY() <= yDestino) {
                    finalizarMovimientoVertical((TrollAmarillo)enemigo);
                }
            }
            finalizarMovimientoVertical((TrollAmarillo)enemigo);
            
        }else {//Horizontal
            if (random.nextInt(200) < 50) { // 0.5% de chance por frame
                iniciarMovimientoVertical((TrollAmarillo)enemigo);
            }
            if(contadorCambio > 50 && random.nextInt(100) < 2) { 
            enemigo.cambiarDireccion(); // Invertir dirección
            contadorCambio = 0;
            }
            int nuevaX = enemigo.getX() + (enemigo.getDireccion() * VELOCIDAD);
            int nuevaY = enemigo.getY() + 5;
            enemigo.setY(nuevaY);
            enemigo.setX(nuevaX);
        }
    }
    private void iniciarMovimientoVertical(TrollAmarillo enemigo) {
        estaMoviendoVertical = true;
        // El Troll ignora colisiones de plataformas mientras se mueve en Y
        
        // Decide si sube o baja
        int direccionY = random.nextBoolean() ? 1 : -1; // 1=Abajo, -1=Arriba
        int proxyYDestino = enemigo.getY() + (direccionY * DISTANCIA_SALTO);
        if(proxyYDestino<LIMITE_INFERIOR_PANTALLA&&proxyYDestino>LIMITE_SUPERIOR_PANTALLA){
            enemigo.setIgnorarPlataforma(true); 
            this.yDestino=proxyYDestino;
        }
    }
    private void finalizarMovimientoVertical(TrollAmarillo enemigo) {
        estaMoviendoVertical = false;
        // Vuelve a colisionar con plataformas
        enemigo.setIgnorarPlataforma(false); 
    }
    
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
        contadorCambio = 0;
    }
    public void recibirColisionConBro(Enemigo enemigo, Bro bro) {
        bro.disminuirVida();
        bro.setX(0);
        bro.setY(0);
        
    }

    public void recibirImpactoDeNieve(Enemigo enemigo) {
        enemigo.setEstrategiaDeMovimiento(new EstrategiaSemiCongelado());
    }

    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }
}
