package Fabricas;

import Personajes.*;
import Plataforma.*;
import PowerUps.*;
import Obstaculos.*;
import Proyectil.*;

public class FabricaElementosJuego { // SACAMOS LOS PARAMETROS ANCHO Y ALTO PORQUE LA FABRICA SE TIENE QUE ENCARGAR DE DECIDIR CON QUE ANVHO Y ALTO CREARLOS
	
	protected FabricaRopero fabricaDeRoperos;
	
	public FabricaElementosJuego(FabricaRopero fabricaDeRoperos) {
		this.fabricaDeRoperos = fabricaDeRoperos;
	} 

	public Bro crearBro(int x,int y) {
		Ropero roperoParaEsteBro = fabricaDeRoperos.crearRoperoBro();
		Bro nuevoBro = new Bro(x, y, 50, 50, roperoParaEsteBro); 
		return nuevoBro;
	} 
	
	public TrollRojo crearTrollRojo(int x, int y) {
		Ropero roperoParaTrollRojo = fabricaDeRoperos.crearRoperoTrollRojo();
		TrollRojo nuevoTrollRojo = new TrollRojo(x, y, 50, 50, roperoParaTrollRojo);
		return nuevoTrollRojo;
	}
	
	public TrollAmarillo crearTrollAmarillo(int x, int y) {
		Ropero roperoParaTrollAmarillo = fabricaDeRoperos.crearRoperoTrollAmarillo();
		TrollAmarillo nuevoTrollAmarillo = new TrollAmarillo(x, y, 50, 50, roperoParaTrollAmarillo);
		return nuevoTrollAmarillo;
	}
	
	public RanaDeFuego crearRanaDeFuego(int x, int y) {
		Ropero roperoParaRanaDeFuego = fabricaDeRoperos.crearRoperoRanaDeFuego();
		RanaDeFuego nuevoRanaDeFuego = new RanaDeFuego(x, y, 50, 50, roperoParaRanaDeFuego);
		return nuevoRanaDeFuego;
	}
	
	public Calabaza crearCalabaza(int x, int y) {
		Ropero roperoParaCalabaza = fabricaDeRoperos.crearRoperoCalabaza();
		Calabaza nuevoCalabaza = new Calabaza(x, y, 50, 50, roperoParaCalabaza);
		return nuevoCalabaza;
	}
	
	public Fantasma crearFantasma(int x, int y) {
		Ropero roperoParaFantasma = fabricaDeRoperos.crearRoperoFantasma();
		Fantasma nuevoFantasma = new Fantasma(x, y, 50, 50, roperoParaFantasma);
		return nuevoFantasma;
	}
	
	public PlataformaMovil crearPlataformaMovil(int x, int y) {
		Ropero roperoParaMovil = fabricaDeRoperos.crearRoperoPlataformaMovil();
		PlataformaMovil nuevoMovil = new PlataformaMovil(x, y, 3, 3, roperoParaMovil);
		return nuevoMovil;
	}
	
	public PlataformaEstatica crearPlataformaEstatica(int x, int y) {
		Ropero roperoParaEstatica = fabricaDeRoperos.crearRoperoPlataformaEstatica();
		PlataformaEstatica nuevaEstatica = new PlataformaEstatica(x, y, 25, 250	, roperoParaEstatica);
		return nuevaEstatica;
	}
	
	public PlataformaQuebradiza crearPlataformaQuebradiza(int x, int y) {
		Ropero roperoParaQuebradiza = fabricaDeRoperos.crearRoperoPlataformaQuebradiza();
		PlataformaQuebradiza nuevaQuebradiza = new PlataformaQuebradiza(x, y, 3, 3, roperoParaQuebradiza);
		return nuevaQuebradiza;
	}
	
	public Escalera crearEscalera(int x, int y) {
		Ropero roperoParaEscalera = fabricaDeRoperos.crearRoperoEscalera();
		Escalera nuevaEscalera = new Escalera(x, y, 3, 3, roperoParaEscalera);
		return nuevaEscalera;
	}
	
	public Trampa crearTrampa(int x, int y) {
		Ropero roperoParaTrampa = fabricaDeRoperos.crearRoperoTrampa();
		Trampa nuevaTrampa = new Trampa(x, y, 3, 3, roperoParaTrampa);
		return nuevaTrampa;
	}
	
	public SueloResbaladizo crearSueloResbaladizo(int x, int y) {
		Ropero roperoParaSueloResbaladizo = fabricaDeRoperos.crearRoperoSueloResbaladizo();
		SueloResbaladizo nuevoSueloResbaladizo = new SueloResbaladizo(x, y, 3, 3, roperoParaSueloResbaladizo);
		return nuevoSueloResbaladizo;
	} 
	
	public Pared crearPared(int x, int y) {
		Ropero roperoParaPared = fabricaDeRoperos.crearRoperoPared();
		Pared nuevaPared = new Pared(x, y, 3, 3, roperoParaPared);
		return nuevaPared;
	}
	
	public ParedDestructible crearParedDestructible(int x, int y) {
		Ropero roperoParaParedDestructible = fabricaDeRoperos.crearRoperoParedDestructible();
		ParedDestructible nuevaParedDestructible = new ParedDestructible(x, y, 3, 3, roperoParaParedDestructible);
		return nuevaParedDestructible;
	}
	
	public DisparoBomba crearDisparoBomba(int x, int y) {
		DisparoBomba disparo = new DisparoBomba(x, y, 3, 3, fabricaDeRoperos.crearRoperoDisparoBomba());
		return disparo;
	}
	
	public Azul crearPowerUpAzul(int x, int y) {
		Azul azul = new Azul(x, y, 20, 20, fabricaDeRoperos.crearRoperoAzul());
		return azul;
	}
	
	public Rojo crearPowerUpRojo(int x, int y) {
		Rojo rojo = new Rojo(x, y, 20, 20, fabricaDeRoperos.crearRoperoRojo());
		return rojo;
	}


	public VidaExtra crearPowerUpVidaExtra(int x, int y) {
		// TODO Auto-generated method stub
		VidaExtra vidaExtra= new VidaExtra(x,y,20,20,fabricaDeRoperos.crearRoperoVidaExtra());
		return vidaExtra;
	}

	public Fruta crearPowerUpFruta(int x, int y) {
		// TODO Auto-generated method stub
		Fruta fruta = new Fruta(x, y, 20, 20, fabricaDeRoperos.crearRoperoFruta());
		return fruta;
	}
}
