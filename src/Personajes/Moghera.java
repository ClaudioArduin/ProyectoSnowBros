package Personajes;

import Estrategias.EstadoBasico;
import Estrategias.EstadoPatrullaAleatoria;
import Fabricas.Ropero;
import Juego.Visitor;

public class Moghera extends Jefe{

	public Moghera(int x, int y, int alto, int ancho, int velocidadInicial, Ropero ropero, EstadoBasico estrategia, int vida) {
		super(x, y, alto, ancho, velocidadInicial, ropero, estrategia, vida);
		// TODO Auto-generated constructor stub
		estadoOriginal = new EstadoPatrullaAleatoria(this, vida);
	}

	@Override
	public void mover() {
		estadoActual.mover();
	}
	
	public void darPuntajePorMuerte() {System.out.println("hola"); miNivel.darPuntaje(5000);}
	
	public void darPuntajePorCongelacion() {System.out.println("hola"); miNivel.darPuntaje(1000);}

	@Override
	public void aceptar(Visitor c) {
		c.visitar(this);
	}

	@Override
	public void visitar(Bro b) {
		estadoActual.recibirColisionConBro(b);
	}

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
		miEstilo.setEstadoActual(i);
	}

	public void visitar(Moghera moghera) {
		
	}

	@Override
	public void visitar(Kamakichi kamakichi) {
	}

	@Override
	public void disparar() {
		miJuego.dispararMoghera(this);
	}

	public void setChoqueConPared() {
		estadoActual.recibirGolpePared();
	}

	public void setImpactosNieve(int dano) {
		estadoActual.recibirImpactoDeNieve(dano);
	}
	
	public void setChocarConSensorFinDeMapa() {
		estadoActual.chocarConSensorFinDeMapa();
	}

}
