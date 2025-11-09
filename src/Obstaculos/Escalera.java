package Obstaculos;

import Fabricas.Ropero;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.Jefe;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;

public class Escalera extends Obstaculo{

	public Escalera(int x, int y, int ancho, int alto, Ropero roperoParaEscalera) {
		super(x, y, alto, ancho, roperoParaEscalera);
	}
	@Override
	public void visitar(Bro b) {b.setChoqueConEscalera(); System.out.println("Bro está colisionando con la escalera");}
	@Override
	public void visitar(TrollAmarillo b) {/*b.setChoqueConEscalera(this);*/}
	@Override
	public void visitar(TrollRojo b) {b.setChoqueConEscalera(this);}
	@Override
	public void visitar(Calabaza b) {}
	@Override
	public void visitar(RanaDeFuego b) {b.setChoqueConEscalera(this);}
	@Override
	public void visitar(Fantasma b) {}
	@Override
	public void visitar(Jefe b) {}

	
}
