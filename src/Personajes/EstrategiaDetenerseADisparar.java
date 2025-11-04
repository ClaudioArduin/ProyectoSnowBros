package Personajes;

public class EstrategiaDetenerseADisparar extends EstrategiaDeMovimiento {
 
    private boolean estaMoviendo = true;
    private int contadorCiclos = 0;
    // Constantes del temporizador (basado en un Game Loop de ~50FPS o 20ms/ciclo)
    // 150 ciclos * 20ms = 3000ms (3 segundos moviéndose)
    private static final int CICLOS_PARA_MOVER = 150; 
    // 50 ciclos * 20ms = 1000ms (1 segundo detenido para disparar)
    private static final int CICLOS_PARA_DISPARAR = 50;
    
    public void mover(Enemigo enemigo) {
        contadorCiclos++; // El temporizador avanza

        if (estaMoviendo) {
            
            // --- ESTADO: MOVIENDO ---
            int nuevaX = enemigo.getX() + (enemigo.getDireccion() * enemigo.getVelocidadX());
            int nuevaY = enemigo.getY() + 5;
            enemigo.setY(nuevaY);
            enemigo.setX(nuevaX);
            
            // Opcional: Actualizar el estado visual (para que la Vista dibuje el sprite correcto)
            if (enemigo.getDireccion() == 1) {
                enemigo.setEstadoVisual(6);
            } else {
                enemigo.setEstadoVisual(7);
            }
                // Verificar si el temporizador de movimiento terminó
            if (contadorCiclos >= CICLOS_PARA_MOVER && enemigo.estaEnSuelo()) {
                // Cambiar a estado de disparo
                	if(enemigo.getDireccion()==1) {
                		enemigo.setEstadoVisual(4);
                	}
                	else {
                		enemigo.setEstadoVisual(5);
                	}
                estaMoviendo = false;
                System.out.println("Enemigo se detiene para disparar.");
                //enemigo.setEstrategiaDeMovimiento(new EstrategiaDetenida());
                contadorCiclos = 0; // Reiniciar temporizador
            }

        } else {
            
            // Estado detenido            
            
            
            // Verificar si el temporizador de disparo terminó
            if (contadorCiclos >= CICLOS_PARA_DISPARAR) {
                boolean auxUnDisparo=true;
                // Acción de disparar
                if (auxUnDisparo) {
                    System.out.println("Enemigo dispara fuego!");
                    
                    //dispararFuego(enemigo); // Llama al método de disparo
                    auxUnDisparo=false;
                }

                // Volver al estado de movimiento
                estaMoviendo = true;
                contadorCiclos = 0; // Reiniciar temporizador
            }
        }
    }
    public void recibirGolpePared(Enemigo enemigo) {
        enemigo.cambiarDireccion();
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
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
        if(estaMoviendo) {
        	if(enemigo.getDireccion()==1) {
        		enemigo.setEstadoVisual(1);
        	}
        	else {
        		enemigo.setEstadoVisual(2);
        	}
        }
    }
    
}