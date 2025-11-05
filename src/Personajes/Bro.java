package Personajes;

import Fabricas.Ropero;
import Juego.Visitor;
import Juego.ModoDeJuego;
import Juego.Sonido;

public class Bro extends Personaje {
    protected int velocidadX;
    protected float velocidadY;
    protected InfoJugador miInformacion;
    protected int danio = 200;

    protected boolean movimientoDerecha;
    protected boolean movimientoIzquierda;
    protected boolean saltando;
    protected static final float GRAVEDAD = 2.8f;     // fuerza de gravedad
    protected static final float IMPULSO_SALTO = -30; // velocidad hacia arriba
    protected  int VELOCIDAD_MOV = 8;     // velocidad horizontal
    
    //atributos agregados para que ande power up azul
    protected int velocidadOriginal;
    protected boolean efectoVelocidadActivo;
    protected float tiempoRestanteEfectoVelocidad; // Tiempo en segundos
    protected int velocidadTemporalAgregada = 0; // Valor a restaurar
    //atributos agregados para que ande power up verde
    protected boolean efectoDanioActivo = false;
    protected float tiempoRestanteEfectoDanio;
    protected int danioTemporalAgregado;
    //sonido
    protected Sonido sonidoSalto;
    public Bro(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
        this.velocidadY = 0;
        this.miEstilo=ropero;
        this.enSuelo = false;
        this.miInformacion = new InfoJugador();
        efectoVelocidadActivo=false;
        tiempoRestanteEfectoVelocidad=0;
        velocidadTemporalAgregada=0;
        velocidadOriginal=VELOCIDAD_MOV;
        sonidoSalto = new Sonido("saltoBro.wav"); 
    }
    //metodos que sirven en power up
    public void actualizar(float tiempoTranscurrido) {
        // --- Efecto de Velocidad Temporal (Poción Azul) ---
        if (efectoVelocidadActivo) {
            tiempoRestanteEfectoVelocidad -= tiempoTranscurrido;
            if (tiempoRestanteEfectoVelocidad <= 0) {
                // Restaurar la velocidad original
                //VELOCIDAD_MOV = velocidadOriginal; 
                VELOCIDAD_MOV-=velocidadTemporalAgregada;
                // Limpiar variables de control
                efectoVelocidadActivo = false;
                velocidadTemporalAgregada = 0;
                miJuego.setVelocidad(VELOCIDAD_MOV);
            }
           
            }
        mover();
        }

        /*// --- Efecto Temporal de Daño (Poción Roja) ---
        if (efectoDanioActivo) {
            tiempoRestanteEfectoDanio -= tiempoTranscurrido;
            
            if (tiempoRestanteEfectoDanio <= 0) {
                disminuirDanio(danioTemporalAgregado); // restaurar daño original
                efectoDanioActivo = false;
                danioTemporalAgregado = 0;
            }
        }*/

        // Después de actualizar efectos, seguís con el resto del comportamiento

    public void aplicarEfectoVelocidadTemporal(int aumento, int duracionMiliSegundos) {
        float duracionSegundos =duracionMiliSegundos / 1000.0f; 

        if (efectoVelocidadActivo) {
            // Si ya está activo, extendemos el tiempo (refresco del power-up)
            tiempoRestanteEfectoVelocidad = duracionSegundos; 
            
            // Si el efecto fuera acumulativo, aquí iría la lógica de apilamiento:
            // if (this.velocidadTemporalAgregada != aumento) {
            //     VELOCIDAD_MOV += aumento;
            //     this.velocidadTemporalAgregada = aumento; // O manejar una lista de efectos
            // }
        } else {
        	//guardamos la velocidad original
        	velocidadOriginal=VELOCIDAD_MOV;
            // Aplicar el nuevo efecto
            this.velocidadTemporalAgregada = aumento; // Guardar cuánto agregamos
            VELOCIDAD_MOV += aumento; // Aplicar el aumento de velocidad
            this.efectoVelocidadActivo = true; // Activar el estado
            this.tiempoRestanteEfectoVelocidad = duracionSegundos; // Fijar el tiempo restante
        }
        // Notificar cambio de velocidad si es necesario
        miJuego.setVelocidad(VELOCIDAD_MOV); 
    }
    //metodo para power up rojo
    public void aplicarEfectoDanioTemporal(int aumento, int duracionMiliSegundos) {
        float duracionSegundos = (float) duracionMiliSegundos / 1000.0f;

        if (efectoDanioActivo) {
            // Refrescar duración si ya está activo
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
    
    public void setPuntaje(int p) {miInformacion.setPuntaje(p);}
    
    public void setVida(int v) {miInformacion.setVida(v);}
    
    public void aumentarDanio(int d) {danio += d;}
    
    public void disminuirDanio(int d) {danio -= d;}
    
    //geters
    
    public float getVelocidadBroY() {
    	return velocidadY;
    }
    public int getPuntaje() {return miInformacion.getPuntaje();}
    //getters
    public int getVelocidad() {return VELOCIDAD_MOV;}
    
    public int getDanio() {return danio;}
    
    public int getVida() {return miInformacion.getVidas();}

	public int getDireccion() {return ultimaDireccion;}
    //velocidades
    public void disminuirVida() {miInformacion.restarVida();}
    
    public void aumentarVelocidad(int velocidad) {VELOCIDAD_MOV += velocidad;}
    
    public void disminuirVelocidad(int velocidad) {VELOCIDAD_MOV -= velocidad;}
    
    //movimientos
    public void moverDerecha(boolean b) {movimientoDerecha = b;}
    
    public void moverIzquierda(boolean b) {movimientoIzquierda = b;}
    
    public void saltar(boolean b) {saltando = b;}
    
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
            sonidoSalto.reproducir();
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
    public void setEstadoVisual(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
    }

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

	public void disparar() {
		miEstilo.setEstadoActual(13);
		
	}
	public String getNombre() {
		return miInformacion.getNombre();
		
	} 

}