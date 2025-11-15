package Juego;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.SwingUtilities;

import Fabricas.*;
import Grafica.ControladorGrafica;
import Grafica.ControladorJuego;
import Personajes.Enemigo;
import Personajes.InfoJugador;
import Personajes.Kamakichi;
import Personajes.Moghera;

public class Juego implements ControladorJuego{
	
	protected Ranking rankingClasico;
	protected Ranking rankingContrareloj;
	protected Ranking rankingSupervivencia;
	protected ModoDeJuego modoActual;
	protected Nivel nivelActual;
	protected GeneradorDeNivel generador;
	protected ControladorGrafica controladorGrafica;
	protected FabricaElementosJuego miFabrica;
	protected InfoJugador miInfo;
	protected boolean deboGenerarJefe = true;
	
	public Juego() {
		rankingClasico = leerRanking("ranking_clasico.txt");
	    rankingContrareloj = leerRanking("ranking_contrareloj.txt");
	    rankingSupervivencia = leerRanking("ranking_supervivencia.txt");
		generador = new GeneradorDeNivel();	
	}
	
	public void generarNivelUno() { 
		controladorGrafica.limpiarPanelNivel();
		nivelActual = new Nivel(this, deboGenerarJefe);
		miFabrica.setNivel(nivelActual);
		generador.generarNivel1(miFabrica, nivelActual);
		nivelActual.iniciarHilos();
		miInfo = new InfoJugador(); 
		setInformacionABro(miInfo);
		controladorGrafica.mostrarPanelNivel();
		nivelActual.setModoJuego(modoActual); 
		modoActual.setJuego(this);
		modoActual.setRankings();
		modoActual.setFabrica(this.miFabrica); 
		modoActual.setNivel(this.nivelActual);
		controladorGrafica.setNumeroNivel(1);
	}

	public void generarNivelDos() {
		nivelActual.pararHilo();
		nivelActual=null;
		controladorGrafica.limpiarPanelNivel();
		nivelActual = new Nivel(this, deboGenerarJefe);
		miFabrica.setNivel(nivelActual);
		generador.generarNivel2(miFabrica, nivelActual);
		setInformacionABro(miInfo);
		controladorGrafica.mostrarPanelNivel();
		modoActual.setNivel(this.nivelActual);
		nivelActual.setModoJuego(modoActual);
		modoActual.activarJuego();
		nivelActual.iniciarHilos();
		controladorGrafica.setNumeroNivel(2);
		nivelActual.actualizarPanelEstadisticas();
		controladorGrafica.setContrareloj();
	}
	
	
	
	public void registrarElemento(ElementoJuego elem){
		controladorGrafica.registrarElemento(elem);
	}

	public void repintarPanel() {
		controladorGrafica.repintarPanel();
	} 
	
	public Nivel getNivel() {
		return nivelActual;
	}
	public int getPuntaje() {
		return nivelActual.getPuntaje();
	}
	public String getNombre() {
		return nivelActual.getNombre();
	}
	
	public ModoDeJuego getModoJuego() {
		return modoActual;
	}
	
	public Ranking getRankingClasico() {
		return rankingClasico;
	}
	
	public Ranking getRankingContrareloj() {
		return rankingContrareloj;
	}
	
	public FabricaElementosJuego getFabrica(){
		return miFabrica;
	}
	
	public Ranking getRankingSupervivencia() {
		return rankingSupervivencia;
	}
	
	public void setControladorGrafica(ControladorGrafica cg) {
        this.controladorGrafica = cg;
	}
	
	private void setInformacionABro(InfoJugador miInfo) {
		nivelActual.setInformacionABro(miInfo);
	}
	
	public void setDominio(int dominio){
		if(dominio == 1){
			miFabrica = new FabricaElementosJuego(new RoperoOriginal(), this);
		}else{
			miFabrica = new FabricaElementosJuego(new RoperoAlternativo(), this);
		}
	}
	
	public void setModoJuego(ModoDeJuego modo) {
		modoActual=modo;
		modoActual.setNivel(nivelActual);
		modoActual.setFabrica(miFabrica);
	}

	public void setMoviendoDerecha(boolean b) {
		nivelActual.moverDerecha(b);
	}
	
	public void setMoviendoIzquierda(boolean b) {
		nivelActual.moverIzquierda(b);
	}

	public void setSaltando(Boolean b) {
		nivelActual.saltar(b); 	
	}

	public void setVida(int v) {
		controladorGrafica.setVida(v);
	}
	
	public void setPuntaje(int p) {
		controladorGrafica.setPuntaje(p);
	}
	 
	public void setVelocidad(int v) {
		controladorGrafica.setVelocidad(v);
	}
	
	public void setDanio(int d) {
		controladorGrafica.setDanio(d);
	}
	
	public void eliminarme(ElementoJuego elemento) {
		controladorGrafica.eliminarme(elemento);
	}

	public void perder() {
		nivelActual.pararHilo();
		controladorGrafica.mostrarPanelGameOver();
		
	}
	public void ganar() {
	    nivelActual.pararHilo();
	    SwingUtilities.invokeLater(new Runnable() {
	        public void run() {
	            if (nivelActual.getNumeroDeNivel() == 1) {
	                generarNivelDos();
	                modoActual.reiniciarTiempo();
	                
	            } else { 
	                boolean mostrar = modoActual.agregarAlRanking(getNombre(), getPuntaje());
	                controladorGrafica.mostrarPanelGanar(mostrar); 
	            }
	        }
	    });
	}

	@Override
	public void dispararNieve() {
	miFabrica.crearDisparoNieve(nivelActual.getBro().getX(), nivelActual.getBro().getY(), nivelActual.getBro().getDireccion(), nivelActual.getBro().getDanio());

	}

	public void disparar(Enemigo e) {
		miFabrica.crearDisparoFuego(e.getX()-e.getAncho(), e.getY(), e.getDireccion(), 0, 800);
	}
	
	public void disparoKamakichi(Kamakichi k) {
	    float[][] direcciones = {{ -5f, -10f }, { -2f, -11f }, {  2f, -11f }, {  5f, -10f }};

	        for (float[] dir : direcciones) {
	            float vx = dir[0];
	            float vy = dir[1];
	            miFabrica.crearDisparoBomba(k.getX() + 70, k.getY(), 0, vx, vy);
	        }
	}
	
	public void dispararMoghera(Moghera m) {
		int startX = m.getX();
	    int startY = m.getY() + 100;
	    float[] velocidadesY = { -3f, 0f, 3f };

	    for (float vy : velocidadesY) miFabrica.crearDisparoFuego(startX, startY, -1, vy, 1500);
	}
	
	private Ranking leerRanking(String nombreArchivo) {
		Ranking rankingCargado = new Ranking();
	    try {
	        FileInputStream archivoALeer = new FileInputStream(nombreArchivo);
	        ObjectInputStream objetoALeer = new ObjectInputStream(archivoALeer);
	        rankingCargado = (Ranking) objetoALeer.readObject();
	        objetoALeer.close();
	        System.out.println("Se cargó: " + nombreArchivo);
	        
	    } catch (FileNotFoundException e) {
	        System.out.println("No se encontró " + nombreArchivo + ". Creando ranking nuevo.");
	        return rankingCargado;
	    } catch (IOException e) {
	        e.printStackTrace();
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    }
	    return rankingCargado;
	}

	@Override
	public void setNombre(String nombre) {
		nivelActual.setNombre(nombre);
		
	}
	
	public void generarJefe() {
		nivelActual.generarJefe();
	}

	public void generarCalabaza() {
		Random random = new Random();
		miFabrica.crearCalabaza(random.nextInt(100, 700), random.nextInt(100, 600));
	}
	
	public void generarFantasma(int x, int y) {
		miFabrica.crearFantasma(x, y);
		nivelActual.aumentarCantIntangibles();
	}
	
	public void generarKamakichi(int x, int y) {
		miFabrica.crearKamakichi(x, y);
	}
	public void generarMoghera(int x, int y) {
		prepararNivelMoghera();
		miFabrica.crearMoghera(x, y);
	}

	public void prepararNivelMoghera() {
		miFabrica.crearPlataformaEstatica(0, 620);
		miFabrica.crearPlataformaEstatica(230, 620);
		miFabrica.crearPlataformaEstatica(460, 620);
		miFabrica.crearPlataformaEstatica(690, 620);
		miFabrica.crearPlataformaEstatica(630, 370);
		miFabrica.crearPlataformaEstatica(0,  500);
		miFabrica.crearPlataformaEstatica(200, 380);
		miFabrica.crearPlataformaEstatica(0, 260);
		miFabrica.crearSensorFinDeMapa(770, 0);
		miFabrica.crearSensorFinDeMapa(0, 0);
		miFabrica.crearPared(0, 40);
		miFabrica.crearPared(767, 40);
		nivelActual.acomodarBro();
		}

	@Override
	public void desactivarJefes() {
		nivelActual.setdeboGenerarJefe(false);
		deboGenerarJefe = false;
	}

	public void actualizarTiempo() {
		controladorGrafica.actualizarTiempo();
	}
}