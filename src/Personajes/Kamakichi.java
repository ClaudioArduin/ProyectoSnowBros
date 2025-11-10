package Personajes;

import Estrategias.EstadoBasico;
import Estrategias.EstrategiaKamakichi;
import Fabricas.Ropero;
import Juego.Visitor;
import Proyectil.DisparoBomba;

public class Kamakichi extends Disparador{

    public Kamakichi(int x, int y, int ancho, int alto, int velocidad, Ropero ropero, int topY, int bottomY) {
        super(x, y, ancho, alto, velocidad, ropero, null);
        estadoActual = new EstrategiaKamakichi(this, topY, bottomY);
        velocidadY=velocidad;
    }

    
	@Override
	public void mover() {
		estadoActual.mover();
		
	}
	
	public void disparar() {
		 miJuego.disparoKamakichi(this);
	}

	public void aceptar(Visitor c) { 
		c.visitar(this);
	}
	
	@Override
	public void visitar(Bro b) {
		b.disminuirVida();
		miJuego.setVida(b.getVida());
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
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setEstadoVisual'");
	}
	@Override
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Kamakichi kamakichi) {
		// TODO Auto-generated method stub
		
	}
}
