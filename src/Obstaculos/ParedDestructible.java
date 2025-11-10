package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
<<<<<<< HEAD
import Personajes.Jefe;
=======
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
import Personajes.Kamakichi;
import Personajes.Moghera;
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
	public void visitar(Bro b) {b.setChoqueConParedDestructible(this);}
	@Override
	public void visitar(TrollAmarillo b) {
		b.setChoqueConParedDestructible(this);
	}
	@Override
	public void visitar(TrollRojo b) {
		b.setChoqueConParedDestructible(this);
	}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {
		b.setChoqueConParedDestructible(this);
	}
	@Override
	public void visitar(Fantasma b) {}

	@Override
<<<<<<< HEAD
	public void visitar(Kamakichi b) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Moghera b) {
=======
	public void visitar(Moghera moghera) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void visitar(Kamakichi kamakichi) {
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		// TODO Auto-generated method stub
		
	}
	
}
