package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;


public class ParedDestructible extends Obstaculo{

	public ParedDestructible(int x, int y, int ancho, int alto, Ropero roperoParaParedDestructible) {
		super(x, y, alto, ancho, roperoParaParedDestructible);
	}
public void eliminarme(){
		miNivel.marcarParaEliminar(this);  
		miJuego.eliminarme(this);
	}

	@Override
	public void visitar(Bro b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(TrollAmarillo b) {
		b.setChoqueConParedDestructible(this);
		
	}

	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueConParedDestructible(this);
		
	}

	@Override
	public void visitar(Calabaza b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueConParedDestructible(this);
		
	}

	@Override
	public void visitar(Fantasma b) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void visitar(Jefe b) {
		// TODO Auto-generated method stub
		
	}

	
	
}
