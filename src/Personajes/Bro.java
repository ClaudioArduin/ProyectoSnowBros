package Personajes;

import java.util.LinkedList;
import Fabricas.Ropero;
import Juego.Visitor;
import Juego.ModoDeJuego;

public class Bro extends Personaje {
    protected int velocidadX;
    protected float velocidadY;
    protected LinkedList<Efecto> efectos;
    protected InfoJugador miInformacion;
    protected int danio = 200;
    protected int ultimaDireccion = 1; //1= derecha, -1= izquierda

    protected boolean movimientoDerecha;
    protected boolean movimientoIzquierda;
    protected boolean saltando;
    protected static final float GRAVEDAD = 2.8f;     // fuerza de gravedad
    protected static final float IMPULSO_SALTO = -31; // velocidad hacia arriba
    protected  int VELOCIDAD_MOV = 8;     // velocidad horizontal
    protected boolean enSuelo;

    public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
        this.velocidadY = 0;
        this.miEstilo=ropero;
        this.enSuelo = false;
        this.miInformacion = new InfoJugador();
    }
    

    public void setEnSuelo(boolean b) {
        enSuelo = b;
        if (b) {
            velocidadY = 0;
        }
    }
    public void setModoJuego(ModoDeJuego modo) {
    	miInformacion.setModoJuego(modo);
    }
    
    public int getPuntaje() {
    	return miInformacion.getPuntaje();
    }
    
    public void disminuirVida() {
    	miInformacion.restarVida();
    }
    
    public void aumentarVelocidad(int velocidad) {
    	VELOCIDAD_MOV += velocidad;
    }
    
    public void disminuirVelocidad(int velocidad) {
    	VELOCIDAD_MOV -= velocidad;
    }
    
    public void setDanio(int d) {
    	danio += d;
    }
    
    public int getVelocidad() {
    	return VELOCIDAD_MOV;
    }
   
    public int getDanio() {
    	return danio;
    }
    
    
    public int getVida() {
    	return miInformacion.getVidas();
    }
    
    public void moverDerecha(boolean b) {
        movimientoDerecha = b;
    }
    
   
    public void moverIzquierda(boolean b) {
        movimientoIzquierda = b;
    }

    public void saltar(boolean b) {
        saltando = b;
    }

    public void mover() {
        //Movimiento lateral
        if (movimientoIzquierda) {
            velocidadX = -VELOCIDAD_MOV;
            miEstilo.setEstadoActual(2); 
            ultimaDireccion= -1;

        } else if (movimientoDerecha) {
            velocidadX = VELOCIDAD_MOV;
            miEstilo.setEstadoActual(6);
            ultimaDireccion = 1;

        } else {
            velocidadX = 0;
            if(ultimaDireccion == 1) {
            	miEstilo.setEstadoActual(4);
            }
            else {
            	miEstilo.setEstadoActual(0);
            }

        }

        x += velocidadX;

        //Salto
        if (saltando && enSuelo) {
            velocidadY = IMPULSO_SALTO;
            enSuelo = false;
            if(ultimaDireccion==1) {
            	miEstilo.setEstadoActual(9);
            }
            else {
            	miEstilo.setEstadoActual(8);
            }

        }

        controlarCaida();

        //Límites de la pantalla
        if (x < 0) x = 0;
        if (x + ancho > 780) x = 780 - ancho;
        if (y + alto > 700) {
            y = 550 - alto;
            enSuelo = true;
            velocidadY = 0;
        }
    }

    public void controlarCaida() {
        // aplica gravedad solo si no está en el suelo
        if (!enSuelo) {
            velocidadY += GRAVEDAD;
            if (velocidadY > 15) velocidadY = 15;
            y += velocidadY;
            if(ultimaDireccion==1) {
            	miEstilo.setEstadoActual(9);
            }
            else {
            	miEstilo.setEstadoActual(8);
            }

        }
    }

   
    public void aceptar(Visitor c) {
        c.visitar(this);
    }
    public void setPuntaje(int p) {
        miInformacion.setPuntaje(p);
    }
    public void setVida(int v) {
    	miInformacion.setVida(v);
    }
    @Override
    public void visitar(Bro b) {}
    @Override
    public void visitar(TrollAmarillo b) {}
    @Override
    public void visitar(TrollRojo b) {}
    @Override
    public void visitar(Calabaza b) {}
    @Override
    public void visitar(RanaDeFuego b) {}
    @Override 
    public void visitar(Fantasma b) {}
    @Override
    protected void setEstadoVisual(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
    }

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}
	
	public float getVelocidadY() {
		return velocidadY;
	}

	public int getDireccion() {
		return ultimaDireccion;
	}

	public void disparar() {
		miEstilo.setEstadoActual(13);
		
	} 

}