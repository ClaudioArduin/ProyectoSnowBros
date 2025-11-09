package Fabricas;

import Personajes.*;
import Plataforma.*;
import PowerUps.*;
import Estrategias.EstadoCayendo;
import Estrategias.EstadoFlotante;
import Obstaculos.*;
import Proyectil.*;

public class FabricaElementosJuego { // SACAMOS LOS PARAMETROS ANCHO Y ALTO PORQUE LA FABRICA SE TIENE QUE ENCARGAR DE DECIDIR CON QUE ANVHO Y ALTO CREARLOS
	
	protected FabricaRopero fabricaDeRoperos;
	public FabricaElementosJuego(FabricaRopero fabricaDeRoperos) {
		this.fabricaDeRoperos = fabricaDeRoperos;
	} 

	public Bro crearBro(int x,int y) {
		Ropero roperoParaEsteBro = fabricaDeRoperos.crearRoperoBro();
		Bro nuevoBro = new Bro(x, y, 64, 64, roperoParaEsteBro); 
		return nuevoBro;
	}  
	
	public TrollRojo crearTrollRojo(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaTrollRojo = fabricaDeRoperos.crearRoperoTrollRojo();
		TrollRojo nuevoTrollRojo = new TrollRojo(x, y, 64, 64, 3, roperoParaTrollRojo,estado);
		estado.setEnemigo(nuevoTrollRojo);
		return nuevoTrollRojo;
	}
	
	public TrollAmarillo crearTrollAmarillo(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaTrollAmarillo = fabricaDeRoperos.crearRoperoTrollAmarillo();
		TrollAmarillo nuevoTrollAmarillo = new TrollAmarillo(x, y, 64, 64, 4, roperoParaTrollAmarillo,estado);
		estado.setEnemigo(nuevoTrollAmarillo);
		return nuevoTrollAmarillo;
	}
	
	public RanaDeFuego crearRanaDeFuego(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaRanaDeFuego = fabricaDeRoperos.crearRoperoRanaDeFuego();
		RanaDeFuego nuevoRanaDeFuego = new RanaDeFuego(x, y, 64, 64, 3, roperoParaRanaDeFuego ,estado);
		estado.setEnemigo(nuevoRanaDeFuego);
		return nuevoRanaDeFuego;
	}
	
	public Calabaza crearCalabaza(int x, int y) {
		EstadoFlotante estado = new EstadoFlotante();
		Calabaza nuevoCalabaza = new Calabaza(x, y, 64, 64, 3, fabricaDeRoperos.crearRoperoCalabaza(),estado);
		estado.setEnemigo(nuevoCalabaza);
		return nuevoCalabaza;
	}
	
	public Fantasma crearFantasma(int x, int y) {
		EstadoFlotante estado = new EstadoFlotante();
		Fantasma nuevoFantasma = new Fantasma(x, y, 64, 64, 3, fabricaDeRoperos.crearRoperoFantasma(),estado);
		estado.setEnemigo(nuevoFantasma);
		return nuevoFantasma;
	}
	
	public PlataformaMovil crearPlataformaMovil(int x, int y) {
		PlataformaMovil nuevoMovil = new PlataformaMovil(x, y, 100, 1, fabricaDeRoperos.crearRoperoPlataformaMovil(), 230, 550);
		return nuevoMovil;
	}
	
	public PlataformaEstatica crearPlataformaEstatica(int x, int y) {
		PlataformaEstatica nuevaEstatica = new PlataformaEstatica(x, y, 1, 220, fabricaDeRoperos.crearRoperoPlataformaEstatica());
		return nuevaEstatica;
	}
	
	public PlataformaQuebradiza crearPlataformaQuebradiza(int x, int y) {
		PlataformaQuebradiza nuevaQuebradiza = new PlataformaQuebradiza(x, y, 1, 220, fabricaDeRoperos.crearRoperoPlataformaQuebradiza());
		return nuevaQuebradiza;
	}
	
	public Escalera crearEscalera(int x, int y) {
	    Escalera escaleraCorta = new Escalera(x, y, 50, 130, fabricaDeRoperos.crearRoperoEscalera());
	    return escaleraCorta;
	}
	
	public Trampa crearTrampa(int x, int y) {
		Trampa nuevaTrampa = new Trampa(x, y, 30, 60, fabricaDeRoperos.crearRoperoTrampa());
		return nuevaTrampa;
	}
	
	public SueloResbaladizo crearSueloResbaladizo(int x, int y) {
<<<<<<< HEAD
		SueloResbaladizo nuevoSueloResbaladizo = new SueloResbaladizo(x, y, 40, 240, fabricaDeRoperos.crearRoperoSueloResbaladizo());
=======
		SueloResbaladizo nuevoSueloResbaladizo = new SueloResbaladizo(x, y, 220, 1, fabricaDeRoperos.crearRoperoSueloResbaladizo());
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
		return nuevoSueloResbaladizo;
	} 
	
	public Pared crearPared(int x, int y) {
		Pared nuevaPared = new Pared(x, y, 20, 700, fabricaDeRoperos.crearRoperoPared());
		return nuevaPared;
	}
	
	public Pared crearParedDePlataforma(int x, int y) {
		Pared nuevaPared = new Pared(x, y, 1, 1, fabricaDeRoperos.crearRoperoParedPlataforma());
		return nuevaPared;
	}

	public SensorBordePlataforma crearSensorBordePlataforma(int x, int y) {
		SensorBordePlataforma nuevoSensor = new SensorBordePlataforma(x, y, 1, 1, fabricaDeRoperos.crearRoperoSensor());
		return nuevoSensor;
	}

	public SensorFinDeMapa crearSensorFinDeMapa(int x, int y) {
		SensorFinDeMapa nuevoSensor = new SensorFinDeMapa(x, y, 1, 1, fabricaDeRoperos.crearRoperoSensor());
		return nuevoSensor;
	}
	
	public ParedDestructible crearParedDestructible(int x, int y) {
		ParedDestructible nuevaParedDestructible = new ParedDestructible(x, y, 30, 90, fabricaDeRoperos.crearRoperoParedDestructible());
		return nuevaParedDestructible;
	}
	
	public DisparoBomba crearDisparoBomba(int x, int y, int direccion) {
		DisparoBomba disparo = new DisparoBomba(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoBomba(), direccion);
		return disparo;
	}
	public DisparoFuego crearDisparoFuego(int x, int y, int direccion) {
		DisparoFuego disparo = new DisparoFuego(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoFuego(), direccion);
		return disparo;
	}
	
	public Azul crearPowerUpAzul(int x, int y,String archivoSonido) {
		Azul azul = new Azul(x, y, 16, 16, fabricaDeRoperos.crearRoperoAzul(), archivoSonido, 300);
		return azul;
	}
	
	public Rojo crearPowerUpRojo(int x, int y,String archivoSonido) {
		Rojo rojo = new Rojo(x, y, 16, 16, fabricaDeRoperos.crearRoperoRojo(), archivoSonido, 300);
		return rojo;
	}
	
	public Fruta crearPowerUpFruta(int x, int y,String archivoSonido) {
		Fruta fruta = new Fruta(x, y, 16, 16, fabricaDeRoperos.crearRoperoFruta(), archivoSonido, 500);
		return fruta;
	}

	public Verde crearPowerUpVerde(int x, int y,String archivoSonido) {
		Verde verde = new Verde(x, y, 16, 16, fabricaDeRoperos.crearRoperoVerde(), archivoSonido, 300);
		return verde;
	}

	public VidaExtra crearPowerUpVidaExtra(int x, int y,String archivoSonido) {
		VidaExtra vidaExtra= new VidaExtra(x, y,16, 16,fabricaDeRoperos.crearRoperoVidaExtra(), archivoSonido, 0);
		return vidaExtra;
	}

	public DisparoNieve crearDisparoNieve(int x, int y, int direccion) {
		DisparoNieve disparo = new DisparoNieve(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoNieve(), direccion);
		return disparo;
	}
	
	public Kamakichi crearKamakichi(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Kamakichi k = new Kamakichi(x, y, 150, 150, 2, fabricaDeRoperos.crearRoperoKamakichi(), estado);
		estado.setEnemigo(k);
		return k;
	}
	
	public Moghera crearMoghera(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Moghera m = new Moghera(x, y, 200 , 200, 2, fabricaDeRoperos.crearRoperoMoghera(), estado);
		estado.setEnemigo(m);
		return m;
	}
}
