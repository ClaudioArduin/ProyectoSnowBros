package Fabricas;

import Personajes.*;
import Plataforma.*;
import PowerUps.*;
import Obstaculos.*;
import Proyectil.*;

public class FabricaElementosJuego { // SACAMOS LOS PARAMETROS ANCHO Y ALTO PORQUE LA FABRICA SE TIENE QUE ENCARGAR DE DECIDIR CON QUE ANVHO Y ALTO CREARLOS
	
	protected FabricaRopero fabricaDeRoperos;
	protected EstrategiaDeMovimiento estrategiaInicialCaer;
	public FabricaElementosJuego(FabricaRopero fabricaDeRoperos) {
		this.fabricaDeRoperos = fabricaDeRoperos;
	} 

	public Bro crearBro(int x,int y) {
		Ropero roperoParaEsteBro = fabricaDeRoperos.crearRoperoBro();
		Bro nuevoBro = new Bro(x, y, 50, 50, roperoParaEsteBro); 
		return nuevoBro;
	} 
	
	public TrollRojo crearTrollRojo(int x, int y) {
		estrategiaInicialCaer= new EstrategiaBasicaDeMovimientoCaida();
		Ropero roperoParaTrollRojo = fabricaDeRoperos.crearRoperoTrollRojo();
		TrollRojo nuevoTrollRojo = new TrollRojo(x, y, 50, 50, roperoParaTrollRojo,estrategiaInicialCaer );
		return nuevoTrollRojo;
	}
	
	public TrollAmarillo crearTrollAmarillo(int x, int y) {
		estrategiaInicialCaer= new EstrategiaBasicaDeMovimientoCaida();
		Ropero roperoParaTrollAmarillo = fabricaDeRoperos.crearRoperoTrollAmarillo();
		TrollAmarillo nuevoTrollAmarillo = new TrollAmarillo(x, y, 50, 50, roperoParaTrollAmarillo,estrategiaInicialCaer);
		return nuevoTrollAmarillo;
	}
	
	public RanaDeFuego crearRanaDeFuego(int x, int y) {
		estrategiaInicialCaer= new EstrategiaBasicaDeMovimientoCaida();
		RanaDeFuego nuevoRanaDeFuego = new RanaDeFuego(x, y, 50, 50, fabricaDeRoperos.crearRoperoRanaDeFuego(),estrategiaInicialCaer);
		return nuevoRanaDeFuego;
	}
	
	public Calabaza crearCalabaza(int x, int y) {
		estrategiaInicialCaer= new EstrategiaBasicaDeMovimientoCaida();
		Calabaza nuevoCalabaza = new Calabaza(x, y, 50, 50, fabricaDeRoperos.crearRoperoCalabaza(),estrategiaInicialCaer);
		return nuevoCalabaza;
	}
	
	public Fantasma crearFantasma(int x, int y) {
		estrategiaInicialCaer= new EstrategiaBasicaDeMovimientoCaida();
		Fantasma nuevoFantasma = new Fantasma(x, y, 50, 50, fabricaDeRoperos.crearRoperoFantasma(),estrategiaInicialCaer);
		return nuevoFantasma;
	}
	
	public PlataformaMovil crearPlataformaMovil(int x, int y) {
		PlataformaMovil nuevoMovil = new PlataformaMovil(x, y, 3, 3, fabricaDeRoperos.crearRoperoPlataformaMovil());
		return nuevoMovil;
	}
	
	public PlataformaEstatica crearPlataformaEstatica(int x, int y) {
		PlataformaEstatica nuevaEstatica = new PlataformaEstatica(x, y, 25, 250	, fabricaDeRoperos.crearRoperoPlataformaEstatica());
		return nuevaEstatica;
	}
	
	public PlataformaQuebradiza crearPlataformaQuebradiza(int x, int y) {
		PlataformaQuebradiza nuevaQuebradiza = new PlataformaQuebradiza(x, y, 3, 3, fabricaDeRoperos.crearRoperoPlataformaQuebradiza());
		return nuevaQuebradiza;
	}
	
	public Escalera crearEscalera(int x, int y) {
		Escalera nuevaEscalera = new Escalera(x, y, 3, 3, fabricaDeRoperos.crearRoperoEscalera());
		return nuevaEscalera;
	}
	
	public Trampa crearTrampa(int x, int y) {
		Trampa nuevaTrampa = new Trampa(x, y, 3, 3, fabricaDeRoperos.crearRoperoTrampa());
		return nuevaTrampa;
	}
	
	public SueloResbaladizo crearSueloResbaladizo(int x, int y) {
		SueloResbaladizo nuevoSueloResbaladizo = new SueloResbaladizo(x, y, 3, 3, fabricaDeRoperos.crearRoperoSueloResbaladizo());
		return nuevoSueloResbaladizo;
	} 
	
	public Pared crearPared(int x, int y) {
		Pared nuevaPared = new Pared(x, y, 20, 250, fabricaDeRoperos.crearRoperoPared());
		return nuevaPared;
	}
	
	public ParedDestructible crearParedDestructible(int x, int y) {
		ParedDestructible nuevaParedDestructible = new ParedDestructible(x, y, 3, 3, fabricaDeRoperos.crearRoperoParedDestructible());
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
	
	public Fruta crearPowerUpFruta(int x, int y) {
		Fruta fruta = new Fruta(x, y, 20, 20, fabricaDeRoperos.crearRoperoFruta());
		return fruta;
	}

	public Verde crearPowerUpVerde(int x, int y) {
		Verde verde = new Verde(x, y, 20, 20, fabricaDeRoperos.crearRoperoVerde());
		return verde;
	}

	public VidaExtra crearPowerUpVidaExtra(int x, int y) {
		VidaExtra vidaExtra= new VidaExtra(x,y,20,20,fabricaDeRoperos.crearRoperoVidaExtra());
		return vidaExtra;
	}

}
