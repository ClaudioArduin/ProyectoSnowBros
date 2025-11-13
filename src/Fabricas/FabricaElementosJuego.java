package Fabricas;

import Personajes.*;
import Plataforma.*;
import PowerUps.*;
import Estrategias.EstadoCayendo;
import Estrategias.EstadoFlotante;
import Juego.Juego;
import Juego.Nivel;
import Obstaculos.*;
import Proyectil.*;

public class FabricaElementosJuego { // SACAMOS LOS PARAMETROS ANCHO Y ALTO PORQUE LA FABRICA SE TIENE QUE ENCARGAR DE DECIDIR CON QUE ANVHO Y ALTO CREARLOS
	
	protected FabricaRopero fabricaDeRoperos;
	protected Juego miJuego;
	protected Nivel miNivel;
	public FabricaElementosJuego(FabricaRopero fabricaDeRoperos, Juego j) {
		this.fabricaDeRoperos = fabricaDeRoperos;
		miJuego = j;
	} 
	
	public void setNivel(Nivel n) {
		miNivel = n;
	}

	public Bro crearBro(int x,int y) {
		Ropero roperoParaEsteBro = fabricaDeRoperos.crearRoperoBro();
		Bro nuevoBro = new Bro(x, y, 64, 64, roperoParaEsteBro); 
		nuevoBro.setNivel(miNivel);
		nuevoBro.setJuego(miJuego);
		miNivel.agregarBro(nuevoBro);
        miJuego.registrarElemento(nuevoBro);
		return nuevoBro;
	}  
	
	public TrollRojo crearTrollRojo(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaTrollRojo = fabricaDeRoperos.crearRoperoTrollRojo();
		TrollRojo nuevoTrollRojo = new TrollRojo(x, y, 64, 64, 3, roperoParaTrollRojo,estado);
		estado.setEnemigo(nuevoTrollRojo);
		nuevoTrollRojo.setNivel(miNivel);
		nuevoTrollRojo.setJuego(miJuego);
        miNivel.agregarEnemigo(nuevoTrollRojo);
        miNivel.agregarElemento(nuevoTrollRojo);
        miNivel.agregarMovible(nuevoTrollRojo);
        miJuego.registrarElemento(nuevoTrollRojo);
		return nuevoTrollRojo;
	}
	
	public TrollAmarillo crearTrollAmarillo(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaTrollAmarillo = fabricaDeRoperos.crearRoperoTrollAmarillo();
		TrollAmarillo nuevoTrollAmarillo = new TrollAmarillo(x, y, 64, 64, 4, roperoParaTrollAmarillo,estado);
		estado.setEnemigo(nuevoTrollAmarillo);
		nuevoTrollAmarillo.setNivel(miNivel);
		nuevoTrollAmarillo.setJuego(miJuego);
        miNivel.agregarEnemigo(nuevoTrollAmarillo);
        miNivel.agregarElemento(nuevoTrollAmarillo);
        miNivel.agregarMovible(nuevoTrollAmarillo);
        miJuego.registrarElemento(nuevoTrollAmarillo);
		return nuevoTrollAmarillo;
	}
	
	public RanaDeFuego crearRanaDeFuego(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Ropero roperoParaRanaDeFuego = fabricaDeRoperos.crearRoperoRanaDeFuego();
		RanaDeFuego nuevoRanaDeFuego = new RanaDeFuego(x, y, 64, 64, 3, roperoParaRanaDeFuego ,estado);
		estado.setEnemigo(nuevoRanaDeFuego);
		nuevoRanaDeFuego.setNivel(miNivel);
		nuevoRanaDeFuego.setJuego(miJuego);
        miNivel.agregarEnemigo(nuevoRanaDeFuego); 
        miNivel.agregarElemento(nuevoRanaDeFuego);
        miNivel.agregarMovible(nuevoRanaDeFuego);
        miJuego.registrarElemento(nuevoRanaDeFuego);
		return nuevoRanaDeFuego;
	}
	
	public Calabaza crearCalabaza(int x, int y) {
		EstadoFlotante estado = new EstadoFlotante();
		Calabaza nuevoCalabaza = new Calabaza(x, y, 64, 64, 3, fabricaDeRoperos.crearRoperoCalabaza(),estado);
		estado.setEnemigo(nuevoCalabaza);
		nuevoCalabaza.setNivel(miNivel);
		nuevoCalabaza.setJuego(miJuego);
        miNivel.agregarEnemigo(nuevoCalabaza);
        miNivel.agregarElemento(nuevoCalabaza);
        miNivel.agregarMovible(nuevoCalabaza);
        miJuego.registrarElemento(nuevoCalabaza);
		return nuevoCalabaza;
	}
	
	public Fantasma crearFantasma(int x, int y) {
		EstadoFlotante estado = new EstadoFlotante();
		Fantasma nuevoFantasma = new Fantasma(x, y, 64, 64, 3, fabricaDeRoperos.crearRoperoFantasma(),estado);
		estado.setEnemigo(nuevoFantasma);
		nuevoFantasma.setNivel(miNivel);
		nuevoFantasma.setJuego(miJuego); 
        miNivel.agregarEnemigo(nuevoFantasma);
        miNivel.agregarElemento(nuevoFantasma);
        miNivel.agregarMovible(nuevoFantasma);
        miJuego.registrarElemento(nuevoFantasma);
		return nuevoFantasma;
	}
	
	public PlataformaMovil crearPlataformaMovil(int x, int y) {
		PlataformaMovil nuevoMovil = new PlataformaMovil(x, y, 140, 1, fabricaDeRoperos.crearRoperoPlataformaMovil(), 230, 550);
		nuevoMovil.setNivel(miNivel);
		nuevoMovil.setJuego(miJuego);
        miNivel.agregarElemento(nuevoMovil);
        miNivel.agregarMovible(nuevoMovil);
        miJuego.registrarElemento(nuevoMovil);
		return nuevoMovil;
	}
	
	public PlataformaEstatica crearPlataformaEstatica(int x, int y) {
		PlataformaEstatica nuevaEstatica = new PlataformaEstatica(x, y, 1, 220, fabricaDeRoperos.crearRoperoPlataformaEstatica());
		nuevaEstatica.setNivel(miNivel);
		nuevaEstatica.setJuego(miJuego);
		miNivel.agregarElemento(nuevaEstatica);
        miJuego.registrarElemento(nuevaEstatica);
		return nuevaEstatica;
	}
	
	public PlataformaQuebradiza crearPlataformaQuebradiza(int x, int y) {
		PlataformaQuebradiza nuevaQuebradiza = new PlataformaQuebradiza(x, y, 1, 220, fabricaDeRoperos.crearRoperoPlataformaQuebradiza());
		nuevaQuebradiza.setNivel(miNivel);
		nuevaQuebradiza.setJuego(miJuego);
		miNivel.agregarElemento(nuevaQuebradiza);
        miJuego.registrarElemento(nuevaQuebradiza);
		return nuevaQuebradiza;
	}
	
	public Escalera crearEscalera(int x, int y) {
	    Escalera escaleraCorta = new Escalera(x, y, 50, 130, fabricaDeRoperos.crearRoperoEscalera());
	    escaleraCorta.setNivel(miNivel);
	    escaleraCorta.setJuego(miJuego);
	    miNivel.agregarElemento(escaleraCorta);
        miJuego.registrarElemento(escaleraCorta);
	    return escaleraCorta;
	}
	
	public Trampa crearTrampa(int x, int y) {
		Trampa nuevaTrampa = new Trampa(x, y, 30, 60, fabricaDeRoperos.crearRoperoTrampa());
		nuevaTrampa.setNivel(miNivel);
		nuevaTrampa.setJuego(miJuego);
		miNivel.agregarElemento(nuevaTrampa);
        miJuego.registrarElemento(nuevaTrampa);
		return nuevaTrampa;
	}
	
	public SueloResbaladizo crearSueloResbaladizo(int x, int y) {
		SueloResbaladizo nuevoSueloResbaladizo = new SueloResbaladizo(x, y, 240, 40, fabricaDeRoperos.crearRoperoSueloResbaladizo());
		nuevoSueloResbaladizo.setNivel(miNivel);
		nuevoSueloResbaladizo.setJuego(miJuego);
		miNivel.agregarElemento(nuevoSueloResbaladizo);
        miJuego.registrarElemento(nuevoSueloResbaladizo);
		return nuevoSueloResbaladizo;
	} 
	
	public Pared crearPared(int x, int y) {
		Pared nuevaPared = new Pared(x, y, 20, 700, fabricaDeRoperos.crearRoperoPared());
		nuevaPared.setNivel(miNivel);
		nuevaPared.setJuego(miJuego);
		miNivel.agregarElemento(nuevaPared);
        miJuego.registrarElemento(nuevaPared);
		return nuevaPared;
	}
	
	public Pared crearParedDePlataforma(int x, int y) {
		Pared nuevaPared = new Pared(x, y, 3, 3, fabricaDeRoperos.crearRoperoParedPlataforma());
		nuevaPared.setNivel(miNivel);
		nuevaPared.setJuego(miJuego);
		miNivel.agregarElemento(nuevaPared);
        miJuego.registrarElemento(nuevaPared);
		return nuevaPared;
	}

	public SensorBordePlataforma crearSensorBordePlataforma(int x, int y) {
		SensorBordePlataforma nuevoSensor = new SensorBordePlataforma(x, y, 1, 1, fabricaDeRoperos.crearRoperoSensor());
		nuevoSensor.setNivel(miNivel);
		nuevoSensor.setJuego(miJuego);
		miNivel.agregarElemento(nuevoSensor);
        miJuego.registrarElemento(nuevoSensor);
		return nuevoSensor;
	}

	public SensorFinDeMapa crearSensorFinDeMapa(int x, int y) {
		SensorFinDeMapa nuevoSensor = new SensorFinDeMapa(x, y, 10, 10, fabricaDeRoperos.crearRoperoPared());
		nuevoSensor.setNivel(miNivel);
		nuevoSensor.setJuego(miJuego);
		miNivel.agregarElemento(nuevoSensor);
        miJuego.registrarElemento(nuevoSensor);
        miNivel.agregarElemento(nuevoSensor);
        miJuego.registrarElemento(nuevoSensor);
		return nuevoSensor;
	}
	
	public ParedDestructible crearParedDestructible(int x, int y) {
		ParedDestructible nuevaParedDestructible = new ParedDestructible(x, y, 30, 90, fabricaDeRoperos.crearRoperoParedDestructible());
		nuevaParedDestructible.setNivel(miNivel);
		nuevaParedDestructible.setJuego(miJuego);
		miNivel.agregarElemento(nuevaParedDestructible);
        miJuego.registrarElemento(nuevaParedDestructible);
		return nuevaParedDestructible;
	}
	 
	public DisparoBomba crearDisparoBomba(int x, int y, int direccion, float vx, float vy) {
		DisparoBomba disparo = new DisparoBomba(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoBomba(), direccion, vx, vy );
		disparo.setNivel(miNivel);
		disparo.setJuego(miJuego);
        miNivel.agregarElemento(disparo);
        miNivel.agregarMovible(disparo);
        miJuego.registrarElemento(disparo);
		return disparo;
	}
	public DisparoFuego crearDisparoFuego(int x, int y, int direccion, float vy, int tiempo) { 
		DisparoFuego disparo = new DisparoFuego(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoFuego(), direccion, vy, tiempo);
		disparo.setNivel(miNivel);
		disparo.setJuego(miJuego);
        miNivel.agregarElemento(disparo);
        miNivel.agregarMovible(disparo);
        miJuego.registrarElemento(disparo);
		return disparo;
	}
	
	public Azul crearPowerUpAzul(int x, int y,String archivoSonido) {
		Azul azul = new Azul(x, y, 16, 16, fabricaDeRoperos.crearRoperoAzul(), archivoSonido, 300);
		azul.setNivel(miNivel);
		azul.setJuego(miJuego);
        miNivel.agregarElemento(azul);
        miNivel.agregarPowerUp(azul);
        miJuego.registrarElemento(azul);
		return azul;
	}
	
	public Rojo crearPowerUpRojo(int x, int y,String archivoSonido) {
		Rojo rojo = new Rojo(x, y, 16, 16, fabricaDeRoperos.crearRoperoRojo(), archivoSonido, 300);
		rojo.setNivel(miNivel);
		rojo.setJuego(miJuego);
		miNivel.agregarPowerUp(rojo);
        miNivel.agregarElemento(rojo);
        miJuego.registrarElemento(rojo);
		return rojo;
	}
	
	public Fruta crearPowerUpFruta(int x, int y,String archivoSonido) {
		Fruta fruta = new Fruta(x, y, 16, 16, fabricaDeRoperos.crearRoperoFruta(), archivoSonido, 500);
		fruta.setNivel(miNivel);
		fruta.setJuego(miJuego);
        miNivel.agregarElemento(fruta);
        miNivel.agregarPowerUp(fruta);
        miJuego.registrarElemento(fruta);
		return fruta;
	}

	public Verde crearPowerUpVerde(int x, int y,String archivoSonido) {
		Verde verde = new Verde(x, y, 16, 16, fabricaDeRoperos.crearRoperoVerde(), archivoSonido, 300);
		verde.setNivel(miNivel);
		verde.setJuego(miJuego);
        miNivel.agregarElemento(verde);
        miNivel.agregarPowerUp(verde);
        miJuego.registrarElemento(verde);
		return verde;
	}

	public VidaExtra crearPowerUpVidaExtra(int x, int y,String archivoSonido) {
		VidaExtra vidaExtra= new VidaExtra(x, y,16, 16,fabricaDeRoperos.crearRoperoVidaExtra(), archivoSonido, 0);
		vidaExtra.setNivel(miNivel);
		vidaExtra.setJuego(miJuego);
        miNivel.agregarElemento(vidaExtra);
        miNivel.agregarPowerUp(vidaExtra);
        miJuego.registrarElemento(vidaExtra);
		return vidaExtra;
	}

	public DisparoNieve crearDisparoNieve(int x, int y, int direccion, int danio) {
		DisparoNieve disparo = new DisparoNieve(x, y, 32, 32, fabricaDeRoperos.crearRoperoDisparoNieve(), direccion, danio);
		disparo.setNivel(miNivel);
		disparo.setJuego(miJuego);
        miNivel.agregarMovible(disparo);
        miNivel.agregarElemento(disparo);
        miJuego.registrarElemento(disparo);
		return disparo;
	}
	
	public Kamakichi crearKamakichi(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Kamakichi k = new Kamakichi(x, y, 150, 150, 2, fabricaDeRoperos.crearRoperoKamakichi(), 50, 500, 20);
		k.setNivel(miNivel);
		k.setJuego(miJuego);
		estado.setEnemigo(k);
        miNivel.agregarEnemigo(k);
        miNivel.agregarElemento(k);
        miNivel.agregarMovible(k);
        miJuego.registrarElemento(k);
		return k;
	}
	
	public Moghera crearMoghera(int x, int y) {
		EstadoCayendo estado = new EstadoCayendo();
		Moghera m = new Moghera(x, y, 200 , 200, 2, fabricaDeRoperos.crearRoperoMoghera(), estado, 20);
		m.setNivel(miNivel);
		m.setJuego(miJuego);
		estado.setEnemigo(m);
        miNivel.agregarEnemigo(m);
        miNivel.agregarElemento(m); 
        miNivel.agregarMovible(m);
        miJuego.registrarElemento(m); 
		return m;
	}
}
