package Estrategias;

import Personajes.Disparador;

public class EstadoPatrullaAleatoria extends EstadoSaltoAleatorio{
	private enum EstadoIA{
		CAMINANDO_ADELANTE,
		CAMINANDO_ATRAS,
		DETENIDO_DISPARANDO,
		MOVIENDO_ARRIBA,
	    MOVIENDO_ABAJO,
	    CAYENDO_NORMAL
	}
	
	
	private static final float gravedad=0.02f;
	
	private Disparador disparador;
	
	private int maxVelocidadCaida=5;
	
	private EstadoIA estadoActual = EstadoIA.CAMINANDO_ADELANTE;
	
	private int tiempoCaminar=180;
	private int tiempoRestanteEstado= tiempoCaminar;
	private boolean haDisparado=false;
	
	public EstadoPatrullaAleatoria(Disparador e, int velocidadSalto, int distanciaSalto) {
		super(e, velocidadSalto, distanciaSalto);
		disparador=e;
	}
	
	public void mover() {
		if(tiempoRestanteEstado<0) {
			tiempoRestanteEstado--;
		}
		switch(estadoActual) {
			case CAMINANDO_ADELANTE:
				enemigo.setVelocidadX(enemigo.getVelocidadInicial());
				enemigo.setX(enemigo.getX() - enemigo.getVelocidadX());
				if(tiempoRestanteEstado==0) {
					estadoActual= EstadoIA.CAMINANDO_ATRAS;
					tiempoRestanteEstado = tiempoCaminar;
				}
				break;
			case CAMINANDO_ATRAS:
				enemigo.setVelocidadX(enemigo.getVelocidadInicial());
				enemigo.setX(enemigo.getX() + enemigo.getVelocidadX());
				if(tiempoRestanteEstado ==0) {
					tomarDecision();
				}
				break;
			case DETENIDO_DISPARANDO:
				enemigo.setVelocidadX(0);
                enemigo.setVelocidadY(0);
				if(!haDisparado) {
					disparador.disparar();
					haDisparado=true;
				}
				if(tiempoRestanteEstado==0) {
					estadoActual = EstadoIA.CAMINANDO_ADELANTE;
					tiempoRestanteEstado = tiempoCaminar;
				}
				break;
			case MOVIENDO_ARRIBA:
				enemigo.setVelocidadX(0);
				int nuevaYSubida = enemigo.getY()-VELOCIDAD_SALTO;
				
				if(nuevaYSubida<=yDestino) {
					enemigo.setY(yDestino);
				}
				else {
					enemigo.setY(nuevaYSubida);
				}
				break;
			case MOVIENDO_ABAJO:
				enemigo.setVelocidadX(0);
				int nuevaYBajada = enemigo.getY() + VELOCIDAD_SALTO;
				
				if(nuevaYBajada>=yDestino) {
					enemigo.setY(yDestino);
				}
				else {
					enemigo.setY(nuevaYBajada);
				}
				break;
			case CAYENDO_NORMAL:
				if(enemigo.getVelocidadY()>maxVelocidadCaida) {
					enemigo.setVelocidadY(maxVelocidadCaida);
				}
				enemigo.setY(enemigo.getY()+enemigo.getVelocidadY());
				if(enemigo.estaEnSuelo()) {
					enemigo.setVelocidadY(0);
					estadoActual = EstadoIA.CAMINANDO_ADELANTE;
				}
				break;
		}
	}
	
	private void tomarDecision() {
		int decision = random.nextInt(100);
		if(decision <20) {
			estadoActual = EstadoIA.MOVIENDO_ARRIBA;
	        yDestino = enemigo.getY() - DISTANCIA_SALTO;
		}
		else if(decision<40) {
			estadoActual = EstadoIA.MOVIENDO_ABAJO;
	        yDestino = enemigo.getY() + DISTANCIA_SALTO;
		}
		else {
			estadoActual = EstadoIA.CAMINANDO_ADELANTE;
	        tiempoRestanteEstado = tiempoCaminar;
		}
		haDisparado=false;
	}
	
}