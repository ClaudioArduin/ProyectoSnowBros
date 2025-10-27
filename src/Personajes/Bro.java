package Personajes;

import java.util.LinkedList;
import Fabricas.Ropero;
import Juego.Colisionable;
import Juego.Colisionador;
import Juego.ModoDeJuego;

public class Bro extends Personaje {
    protected int velocidadX;
    protected float velocidadY;
    protected LinkedList<Efecto> efectos;
    protected InfoJugador miInformacion;
    protected int danio = 200;

    protected boolean movimientoDerecha;
    protected boolean movimientoIzquierda;
    protected boolean saltando;

    protected static final float GRAVEDAD = 2.8f;     // fuerza de gravedad
    protected static final float IMPULSO_SALTO = -20; // velocidad hacia arriba
    protected  int VELOCIDAD_MOV = 8;     // velocidad horizontal
    protected boolean enSuelo;

    public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
        this.velocidadY = 0;
        this.enSuelo = false;
        this.miInformacion = new InfoJugador();
    }

    public void moverDerecha(boolean b) {
        movimientoDerecha = b;
    }
    
    public void setModoJuego(ModoDeJuego modo) {
    	miInformacion.setModoJuego(modo);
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
        } else if (movimientoDerecha) {
            velocidadX = VELOCIDAD_MOV;
        } else {
            velocidadX = 0;
        }

        x += velocidadX;

        //Salto
        if (saltando && enSuelo) {
            velocidadY = IMPULSO_SALTO;
            enSuelo = false;
        }

        controlarCaida();

        //Límites de la pantalla
        if (x < 0) x = 0;
        if (x + ancho > 780) x = 780 - ancho;
        if (y + alto > 550) {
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
        }
    }

    public void setEnSuelo(boolean b) {
        enSuelo = b;
        if (b) {
            velocidadY = 0;
        }
    }
    
    public int getVelocidad() {
    	return VELOCIDAD_MOV;
    }
    
    public void aumentarVelocidad(int velocidad) {
    	VELOCIDAD_MOV += velocidad;
    }
    public void disminuirVelocidad(int velocidad) {
    	VELOCIDAD_MOV -= velocidad;
    }
    
    
    public int getDanio() {
    	return danio;
    }
    
    public void setDanio(int d) {
    	danio += d;
    }
    public int getVida() {
    	return miInformacion.getVidas();
    }
    
    public void disminuirVida() {
    	miInformacion.restarVida();
    }

    public void chocar(Colisionable c) {
        c.afectar(this);
    }
    public int getPuntaje() {
    	return miInformacion.getPuntaje();
    }

    @Override
    public void afectar(Bro b) {}
    @Override
    public void afectar(TrollAmarillo b) {}
    @Override
    public void afectar(TrollRojo b) {}
    @Override
    public void afectar(Calabaza b) {}
    @Override
    public void afectar(RanaDeFuego b) {}
    @Override
    public void afectar(Fantasma b) {}
    @Override
    public void afectar(Jefe b) {}

}