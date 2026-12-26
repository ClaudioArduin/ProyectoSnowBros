package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;
import Juego.ElementoJuego;
import Juego.ModoDeJuego;
import Juego.Sonido;

public class Bro extends Personaje {
	
    protected InfoJugador miInformacion;
    protected int danio = 1;

    protected boolean movimientoDerecha;
    protected boolean movimientoIzquierda;
    protected boolean saltando;
    protected static final int GRAVEDAD = 3;     
    protected static final int IMPULSO_SALTO = -30; 
    protected  int VELOCIDAD_MOV = 6;    
    protected int velocidadOriginal;
    protected boolean efectoVelocidadActivo;
    protected float tiempoRestanteEfectoVelocidad; 
    protected int velocidadTemporalAgregada = 0; 
    protected boolean efectoDanioActivo = false;
    protected float tiempoRestanteEfectoDanio;
    protected int danioTemporalAgregado;
    protected Sonido sonidoSalto;
    protected boolean estaEnEscalera;
    protected boolean enPlataformaEspecial;
    protected int xAnterior, yAnterior;
    protected static final float DURACION_INVULNERABLE = 3f;
    protected float tiempoInvulnerable;
    

    public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
        miInformacion = new InfoJugador();
        efectoVelocidadActivo=false;
        tiempoRestanteEfectoVelocidad=0;
        velocidadTemporalAgregada=0;
        velocidadOriginal=VELOCIDAD_MOV;
        enPlataformaEspecial = false;
        sonidoSalto = new Sonido("saltoBro.wav"); 
        
    }
    public void actualizar(float tiempoTranscurrido) {
    	if(tiempoInvulnerable > 0) tiempoInvulnerable -= tiempoTranscurrido;
        if (efectoVelocidadActivo) { 
            tiempoRestanteEfectoVelocidad -= tiempoTranscurrido;
            if (tiempoRestanteEfectoVelocidad <= 0) {
                VELOCIDAD_MOV-=velocidadTemporalAgregada;
                efectoVelocidadActivo = false;
                velocidadTemporalAgregada = 0;
                miJuego.setVelocidad(VELOCIDAD_MOV);
            }
           
            }
        
        if (efectoDanioActivo) {
            tiempoRestanteEfectoDanio -= tiempoTranscurrido;
            
            if (tiempoRestanteEfectoDanio <= 0) {
                disminuirDanio(danioTemporalAgregado);
                miJuego.setDanio(1);
                efectoDanioActivo = false;
                danioTemporalAgregado = 0;
            }
        }
    } 

    public void aplicarEfectoVelocidadTemporal(int aumento, int duracionMiliSegundos) {
        float duracionSegundos =duracionMiliSegundos / 1000.0f; 

        if (efectoVelocidadActivo) {
            tiempoRestanteEfectoVelocidad = duracionSegundos; 
        } else {
        	velocidadOriginal=VELOCIDAD_MOV;
            this.velocidadTemporalAgregada = aumento; 
            VELOCIDAD_MOV += aumento; 
            this.efectoVelocidadActivo = true; 
            this.tiempoRestanteEfectoVelocidad = duracionSegundos; 
        }
        miJuego.setVelocidad(VELOCIDAD_MOV); 
    }
    public void aplicarEfectoDanioTemporal(int duracionMiliSegundos) {
        float duracionSegundos = duracionMiliSegundos / 1000.0f;
        
        if (efectoDanioActivo) {
            tiempoRestanteEfectoDanio = duracionSegundos;
        } else {
            aumentarDanio();
            danioTemporalAgregado = 1;
            efectoDanioActivo = true;
            tiempoRestanteEfectoDanio = duracionSegundos;
        }
    }

    public void setEnSuelo(boolean b) {
        enSuelo = b;
        if (b) {
            velocidadY = 0;
        }
    }
    public void setModoJuego(ModoDeJuego modo) {miInformacion.setModoJuego(modo);}
    
    public void aumentarPuntaje(int p) {
    	miInformacion.aumentarPuntaje(p);
    	miJuego.setPuntaje(getPuntaje());
    	
    }
    
    public void setVida(int v) {
    	miInformacion.setVida(v);
    	miJuego.setVida(getVida());
    }
    
    public boolean esInvulnerable() {
    	return tiempoInvulnerable>0;
    }
    
    @Override
    public boolean esInvisible() {
    	return !esInvulnerable() || (int) (tiempoInvulnerable * 10) %2 == 0;
    }
    
    public void restablecerPos() {
    	x = 100;
    	y  = 100;
    }
    
    public void restablecerVelocidad() {
    	VELOCIDAD_MOV = velocidadOriginal;
    	miJuego.setVelocidad(VELOCIDAD_MOV);
    }
    
    public void setInfoJugador(InfoJugador info) {miInformacion = info;}
    
    public void aumentarDanio() {danio++;}
    
    public void disminuirDanio(int d) {danio--;}
    
    public void setNombre(String nombre) {miInformacion.setNombre(nombre);}
    
    public void setMoviendoDerecha(boolean b) {movimientoDerecha=b;}
    
    public void setMoviendoIzquierda(boolean b) {movimientoDerecha=b;}
    
    public void setVelocidad (int velocidad) {
    	VELOCIDAD_MOV = velocidad;
    	miJuego.setVelocidad(velocidad);
    }
    
    public void setEnSueloEspecial(boolean b) {
    	enPlataformaEspecial = b;
    }
    
    public void setChoqueConEscalera(boolean b) {estaEnEscalera=b;}
    
    public boolean moviendoDerecha() {
    	return movimientoDerecha;
    }
     
    public boolean moviendoIzquierda() {
    	return movimientoIzquierda;
    }
    
    public int getPuntaje() {return miInformacion.getPuntaje();}
    
    public boolean getEnEscalera() {
    	return estaEnEscalera;
    }
    
    public int getVelocidad() {return VELOCIDAD_MOV;}
    
    public int getDanio() {return danio;}
    
    public int getVida() {return miInformacion.getVidas();}

	public int getDireccion() {return ultimaDireccion;}
	
	public boolean getEnSueloEspecial() {return enPlataformaEspecial;}
	
	public String getNombre() {return miInformacion.getNombre();}
	
    public void disminuirVida() {
    	if (esInvulnerable()) return;
    	tiempoInvulnerable = DURACION_INVULNERABLE;
    	miInformacion.restarVida();
    	miJuego.setVida(getVida());
    	restablecerPos();
    }
    
    public void aumentarVelocidad(int velocidad) {
    	VELOCIDAD_MOV += velocidad;
    	miJuego.setVelocidad(VELOCIDAD_MOV);
    }
    
    public void disminuirVelocidad(int velocidad) {
    	VELOCIDAD_MOV -= velocidad;
    	miJuego.setVelocidad(VELOCIDAD_MOV);
    }
    public void moverDerecha(boolean b) {movimientoDerecha = b;}
    
    public void moverIzquierda(boolean b) {movimientoIzquierda = b;}
    
    public void saltar(boolean b) {saltando = b;}
    
    public void mover() {
    		xAnterior= x;
    		yAnterior= y;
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
	            miEstilo.setEstadoActual((ultimaDireccion == 1) ? 4 : 0);
	
	        }
	
	        x += velocidadX;
        if (saltando && enSuelo && !estaEnEscalera) {
            velocidadY = IMPULSO_SALTO;
            enSuelo = false;
            sonidoSalto.reproducir();
             

        }
        if(estaEnEscalera){
        	velocidadY=0;
        	if(saltando) {
        		y-=5;
        		miEstilo.setEstadoActual(15);
        	}
        	else if(!saltando && !enSuelo) {
        		y+=5;
        		miEstilo.setEstadoActual(15);
        	}
        }
        
        if(!estaEnEscalera) {
        	controlarCaida();
        }
        if (x < 0) x = 0;
        if (x + ancho > 780) x = 780 - ancho;
        if (y + alto > 700) {
            y = 550 - alto;
            enSuelo = true;
            velocidadY = 0;
        }
        estaEnEscalera=false;
    }
    public void controlarCaida() {
        if (!enSuelo) {
            velocidadY += GRAVEDAD;
            if (velocidadY > 15) velocidadY = 15;
            y += velocidadY;
            miEstilo.setEstadoActual((ultimaDireccion == 1) ? 9 : 8);
        }
    }
    
    public void setChoqueConPared(ElementoJuego pared) {
    	if (xAnterior + ancho <= pared.getX()) {
    		x= pared.getX() - ancho;
    	}   else if (xAnterior >= pared.getX() +pared.getAncho()) {
    		x = pared.getX() + pared.getAncho();
    	}
    }
    
    public boolean aterrizar(ElementoJuego suelo) {
        boolean desdeArriba = velocidadY >= 0 && yAnterior + alto <= suelo.getY() + 1;
        if (desdeArriba) {
            y = suelo.getY() - alto + 1;
            setEnSuelo(true);
        }
        return desdeArriba;
    }
    
    public void aceptar(Visitor c) {
        c.visitar(this);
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
    public void setEstadoVisual(int i) {}


	public void disparar() {
		miEstilo.setEstadoActual(13);	
	}
	@Override
	public void visitar(Moghera moghera) {}
	@Override
	public void visitar(Kamakichi kamakichi) {}
}