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

public class Trampa extends Obstaculo{

	public Trampa(int x, int y, int ancho, int alto, Ropero roperoParaTrampa) {
		super(x, y, alto, ancho, roperoParaTrampa);
	}

	@Override
	public void visitar(Bro b) {
        b.disminuirVida();
	}
	@Override
	public void visitar(TrollAmarillo b) {b.setChoqueConTrampa();}
	@Override
	public void visitar(TrollRojo b) {b.setChoqueConTrampa();}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {b.setChoqueConTrampa();}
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
