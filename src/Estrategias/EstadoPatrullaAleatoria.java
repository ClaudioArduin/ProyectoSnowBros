package Estrategias;

import java.util.Random;

import Personajes.Bro;
import Personajes.Disparador;
import Personajes.Moghera;

public class EstadoPatrullaAleatoria extends EstadoBasico{
	
	protected int tiempoEstrategia=200;
	protected int posicionMax=450;
	protected boolean disparando;
	protected boolean saltando;
	protected Disparador enemigo;

	public EstadoPatrullaAleatoria(Disparador d) {
		enemigo=d;
	}

	@Override
	public void mover() {
		if(!disparando && !saltando && enemigo.getX()<posicionMax) {
			enemigo.setX(enemigo.getX()+enemigo.getVelocidadX()*enemigo.getDireccion());
			enemigo.setY(enemigo.getY()-5);
		}
		else if(enemigo.getX()>=posicionMax && !disparando && !saltando) {
			enemigo.cambiarDireccion();
		}
		else if(enemigo.getX()==670) {
			cambiarEstrategia();
		}
	}

	public void cambiarEstrategia() {
		Random random = new Random();
		int i=random.nextInt(2);
		if(i==0) {
			enemigo.disparar();
			disparando=true;
		}
		else {
			saltar();
			saltando=true;
		}
	}
	
	@Override
	public int getClaveVisual() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void recibirColisionConBro(Bro bro) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void chocarConPlataforma() {
		// TODO Auto-generated method stub
		
	}
}
