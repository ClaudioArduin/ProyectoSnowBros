package Estrategias;

import Obstaculos.Escalera;
import Personajes.Bro;
import Personajes.Disparador;

public class EstadoDisparando extends EstadoBasico {
 
    private boolean estaMoviendo = true;
    private int contadorCiclos = 0;
    // Constantes del temporizador (basado en un Game Loop de ~50FPS o 20ms/ciclo)
    // 150 ciclos * 20ms = 3000ms (3 segundos moviéndose)
    private static final int CICLOS_PARA_MOVER = 150; 
    // 50 ciclos * 20ms = 1000ms (1 segundo detenido para disparar)
    private static final int CICLOS_PARA_DISPARAR = 50;
    protected Disparador enemigo;
    
    public EstadoDisparando(Disparador e) {
        enemigo=e;
	}
    
    public void setEnemigo(Disparador e) {
        enemigo= e;
    }

    public void mover() {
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
                    enemigo.setEstadoVisual(8);
                }
                else {
                		enemigo.setEstadoVisual(9);
                	}
                    estaMoviendo = false;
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
                        //dispararFuego(enemigo); // Llama al método de disparo
                    auxUnDisparo=false;
                    enemigo.disparar();
                }
                
                // Volver al estado de movimiento
                estaMoviendo = true;
                contadorCiclos = 0; // Reiniciar temporizador
            }
        }
    }
    public void recibirGolpePared() {
        enemigo.cambiarDireccion();
    }


    @Override
    public int getClaveVisual() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClaveVisual'");
    }

    public void chocarConEscalera(Escalera escalera){
        int distanciaASubir=enemigo.getY()-escalera.getY()+enemigo.getAlto();
        EstadoEscalera estadoEscalera=new EstadoEscalera(enemigo);
		estadoEscalera.setCiclos(distanciaASubir);
		enemigo.setEstado(estadoEscalera);
    }

    public void recibirImpactoDeNieve() {
        enemigo.setEstado(new EstadoSemiCongelado(enemigo));
    }
    public void chocarConPlataforma() {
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
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
	}
	
}