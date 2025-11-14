package Personajes;

import Estrategias.EstrategiaKamakichi;
import Fabricas.Ropero;
import Juego.Visitor;

public class Kamakichi extends Jefe{

    public Kamakichi(int x, int y, int ancho, int alto, int velocidad, Ropero ropero, int topY, int bottomY, int vida) {
        super(x, y, alto, ancho, velocidad, ropero, null, vida);
        estadoOriginal = new EstrategiaKamakichi(this, topY, bottomY, vida);
        estadoActual = estadoOriginal;
        velocidadY=velocidad;
    }

    
	@Override
	public void mover() {
		System.out.println(miEstilo.getEstadoActual());
		estadoActual.mover();
	} 
	
	public void disparar() {
		 miJuego.disparoKamakichi(this);
	}
	
	public void chocarConPlataforma() {
		estadoActual.chocarConPlataforma();
	}
	
	public void darPuntajePorMuerte() {miNivel.darPuntaje(5000);}
	
	public void darPuntajePorCongelacion() {miNivel.darPuntaje(1000);}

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
	@Override
	public void visitar(Moghera moghera) {}
	@Override
	public void visitar(Kamakichi kamakichi) {}


	@Override
	public void setImpactosNieve(int dano) {
		estadoActual.recibirImpactoDeNieve(dano);
	}
}
