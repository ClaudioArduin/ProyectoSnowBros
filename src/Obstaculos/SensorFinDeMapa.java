package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class SensorFinDeMapa extends Obstaculo {
    
    public SensorFinDeMapa(int x, int y, int alto, int ancho, Ropero ropero) {
        super(x, y, alto, ancho, ropero);
    }

    @Override
	public void visitar(Bro b) {}
	
    @Override
	public void visitar(TrollAmarillo b) {
		b.setChocarConSensorFinDeMapa();
	}

	@Override
	public void visitar(TrollRojo b) {
		b.setChocarConSensorFinDeMapa();
	}

	@Override
	public void visitar(Calabaza b) {	}

	@Override
	public void visitar(RanaDeFuego b) {
		b.setChocarConSensorFinDeMapa();
	}
	@Override

	public void visitar(Fantasma b) {}

	@Override
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Moghera b) {
		// TODO Auto-generated method stub
		
	}
}
