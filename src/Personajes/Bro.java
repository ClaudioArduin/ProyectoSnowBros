package Personajes;

import Estrategias.EstadoBasico;
import Estrategias.EstadoEscalera;
import Fabricas.Ropero;
import Juego.Visitor;
import Obstaculos.Pared;
import Obstaculos.ParedDestructible;
import Juego.ElementoJuego;
import Juego.ModoDeJuego;
import Juego.Sonido;

public class Bro extends Personaje {
	
    protected InfoJugador miInformacion;
    protected int danio = 200;

    protected boolean movimientoDerecha;
    protected boolean movimientoIzquierda;
    protected boolean saltando;
    protected static final int GRAVEDAD = 3;     
    protected static final int IMPULSO_SALTO = -30; 
    protected  int VELOCIDAD_MOV = 8;    
    
    //atributos agregados para que ande power up azul
    protected int velocidadOriginal;
    protected boolean efectoVelocidadActivo;
    protected float tiempoRestanteEfectoVelocidad; 
    protected int velocidadTemporalAgregada = 0; 
    //atributos agregados para que ande power up rojo
    protected boolean efectoDanioActivo = false;
    protected float tiempoRestanteEfectoDanio;
    protected int danioTemporalAgregado;
    //sonido
    protected Sonido sonidoSalto;
    //escalera
    protected boolean estaEnEscalera;
    protected boolean enPlataformaResbaladiza;
    

    public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
        miInformacion = new InfoJugador();
        efectoVelocidadActivo=false;
        tiempoRestanteEfectoVelocidad=0;
        velocidadTemporalAgregada=0;
        velocidadOriginal=VELOCIDAD_MOV;
        enPlataformaResbaladiza = false;
        sonidoSalto = new Sonido("saltoBro.wav"); 
        
    }
    //metodos que sirven en power up
    public void actualizar(float tiempoTranscurrido) {
        // --- Efecto de Velocidad Temporal (Poción Azul) ---
        if (efectoVelocidadActivo) {
            tiempoRestanteEfectoVelocidad -= tiempoTranscurrido;
            if (tiempoRestanteEfectoVelocidad <= 0) {
                VELOCIDAD_MOV-=velocidadTemporalAgregada;
                // Limpiar variables de control
                efectoVelocidadActivo = false;
                velocidadTemporalAgregada = 0;
                miJuego.setVelocidad(VELOCIDAD_MOV);
            }
           
            }
        
        

        //  Efecto Temporal de Daño (Poción Roja) 
        if (efectoDanioActivo) {
            tiempoRestanteEfectoDanio -= tiempoTranscurrido;
            
            if (tiempoRestanteEfectoDanio <= 0) {
                disminuirDanio(danioTemporalAgregado); // restaurar daño original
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
    //metodo para power up rojo
    public void aplicarEfectoDanioTemporal(int aumento, int duracionMiliSegundos) {
        float duracionSegundos = duracionMiliSegundos / 1000.0f;

        if (efectoDanioActivo) {
            tiempoRestanteEfectoDanio = duracionSegundos;
        } else {
            aumentarDanio(aumento);
            danioTemporalAgregado = aumento;
            efectoDanioActivo = true;
            tiempoRestanteEfectoDanio = duracionSegundos;
        }
    }

    //setters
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
    
    public void restablecerPos() {
    	x = 100;
    	y  = 100;
    }
    
    public void setInfoJugador(InfoJugador info) {miInformacion = info;}
    
    public void aumentarDanio(int d) {danio += d;}
    
    public void disminuirDanio(int d) {danio -= d;}
    
    public void setNombre(String nombre) {miInformacion.setNombre(nombre);}
    
    public void setMoviendoDerecha(boolean b) {movimientoDerecha=b;}
    
    public void setMoviendoIzquierda(boolean b) {movimientoDerecha=b;}
  //metodos para cuando suba la escalera
    
    public void setVelocidad (int velocidad) {
    	VELOCIDAD_MOV = velocidad;
    }
    
    public void setEnSueloResbaladizo(boolean b) {
    	enPlataformaResbaladiza = b;
    }
    
    public void setChoqueConEscalera(boolean b) {estaEnEscalera=b;}
  //getters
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
	
	public boolean getEnSueloResbaladizo() {return enPlataformaResbaladiza;}
	
	public String getNombre() {return miInformacion.getNombre();}
    //velocidades 
    public void disminuirVida() {
    	miInformacion.restarVida();
    	miJuego.setVida(getVida());
    	restablecerPos();
    }
    
    public void aumentarVelocidad(int velocidad) {VELOCIDAD_MOV += velocidad;}
    
    public void disminuirVelocidad(int velocidad) {VELOCIDAD_MOV -= velocidad;}
    
    //movimientos
    public void moverDerecha(boolean b) {movimientoDerecha = b;}
    
    public void moverIzquierda(boolean b) {movimientoIzquierda = b;}
    
    public void saltar(boolean b) {saltando = b;}
    
    public void mover() {
        //Movimiento lateral si no esta en escalera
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
        //Salto
        if (saltando && enSuelo && !estaEnEscalera) {
            velocidadY = IMPULSO_SALTO;
            enSuelo = false;
            sonidoSalto.reproducir();
             

        }
        //escalera
        if(estaEnEscalera){
        	if(saltando) {
        		y-=5;
        		miEstilo.setEstadoActual(15);
        	}
        	else if(!saltando && !enSuelo) {
        		y+=5;
        		miEstilo.setEstadoActual(15);
        	}
        }
        
        //caida por gravedad si no esta en la escalera
        if(!estaEnEscalera) {
        	controlarCaida();
        }
        //Límites de la pantalla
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
        // aplica gravedad solo si no está en el suelo
        if (!enSuelo) {
            velocidadY += GRAVEDAD;
            if (velocidadY > 15) velocidadY = 15;
            y += velocidadY;
            miEstilo.setEstadoActual((ultimaDireccion == 1) ? 9 : 8);
        }
    }
    
    public void setChoqueConPared(ElementoJuego pared) {
    	x =(ultimaDireccion == 1) ? pared.getX() - ancho +6 : pared.getX() + pared.getAncho()-6;
        velocidadX = 0; 
        movimientoDerecha = false;
        movimientoIzquierda = false;      
    }
    
    public void setChoqueConParedDestructible(ParedDestructible pared) {
    	x =(ultimaDireccion == 1) ? pared.getX() - ancho +6 : pared.getX() + pared.getAncho()-6;
        velocidadX = 0; 
        movimientoDerecha = false;
        movimientoIzquierda = false;       
    }
    
    //visitor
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
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}
}