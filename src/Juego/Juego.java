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
import Obstaculos.Pared;
import Personajes.Calabaza;
import Personajes.Enemigo;
import Personajes.Fantasma;
import Personajes.InfoJugador;
import Personajes.Kamakichi;
import Personajes.Moghera;
import Plataforma.PlataformaEstatica;
import PowerUps.GeneradorRandomPowerUp;
import Proyectil.*;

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
	
	public Juego() {
		rankingClasico = leerRanking("ranking_clasico.txt");
	    rankingContrareloj = leerRanking("ranking_contrareloj.txt");
	    rankingSupervivencia = leerRanking("ranking_supervivencia.txt");
		generador = new GeneradorDeNivel();	
	}
	
	public void generarNivelUno() { 
		controladorGrafica.limpiarPanelNivel();
		nivelActual = generador.generarNivel1(miFabrica, this);
		registrarBro();
		nivelActual.iniciarHilos();
		miInfo = new InfoJugador();
		setInformacionABro(miInfo);
		controladorGrafica.mostrarPanelNivel();
		nivelActual.setModoJuego(modoActual); 
		modoActual.setJuego(this);
		modoActual.setRankings();
		modoActual.setFabrica(this.miFabrica); 
		modoActual.setNivel(this.nivelActual);
		miFabrica.setNivel(nivelActual);
	}

	public void generarNivelDos() {
		nivelActual.pararHilo();
		nivelActual=null;
		controladorGrafica.limpiarPanelNivel();
		nivelActual = generador.generarNivel2(miFabrica, this);
		registrarObservers();
		registrarBro();
		setInformacionABro(miInfo);
		controladorGrafica.mostrarPanelNivel();
		nivelActual.setModoJuego(modoActual);
		modoActual.setJuego(this);
		modoActual.setJuego(this);
		modoActual.activarJuego();
		modoActual.setRankings();
		modoActual.setFabrica(this.miFabrica); 
		modoActual.setNivel(this.nivelActual);
		miFabrica.setNivel(nivelActual);
		nivelActual.iniciarHilos();
	}
	
	public void registrarObservers() {
		LinkedList<ElementoJuego> elementosDeJuego; 
		elementosDeJuego=nivelActual.getElementosJuego();
		for(ElementoJuego elem:elementosDeJuego) {
			controladorGrafica.registrarElemento(elem);
		}
	}

	public void registrarBro() {
		controladorGrafica.registrarElemento(nivelActual.getBro());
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
	            } else { 
	                boolean mostrar = modoActual.agregarAlRanking(getNombre(), getPuntaje());
	                controladorGrafica.mostrarPanelGanar(mostrar); 
	            }
	        }
	    });
	}

	@Override
	public void dispararNieve() {
		DisparoNieve disparo = miFabrica.crearDisparoNieve(nivelActual.getBro().getX(), nivelActual.getBro().getY(), nivelActual.getBro().getDireccion(), nivelActual.getBro().getDanio());
		nivelActual.agregarMovible(disparo);
		nivelActual.agregarElemento(disparo);
		disparo.setJuego(this);
		disparo.setNivel(nivelActual);
		nivelActual.disparaBro(disparo);
	}

	public void disparar(Enemigo e) {
		DisparoFuego disparo = miFabrica.crearDisparoFuego(e.getX()-e.getAncho(), e.getY(), e.getDireccion());
		nivelActual.agregarMovible(disparo);
		nivelActual.agregarElemento(disparo);
		disparo.setJuego(this);
		disparo.setNivel(nivelActual);
	}
	
	public void disparoKamakichi(Kamakichi k) {
	    float[][] direcciones = { { -4f, -7f }, {  0f, -8f }, {  4f, -7f } };

	        for (float[] dir : direcciones) {
	            float vx = dir[0];
	            float vy = dir[1];
	            DisparoBomba disparo = miFabrica.crearDisparoBomba(k.getX(), k.getY(), 0, vx, vy);
				nivelActual.agregarMovible(disparo);
				nivelActual.agregarElemento(disparo);
				disparo.setJuego(this);
				disparo.setNivel(nivelActual);
	        }
	}
	
	public void dispararMoghera(Moghera m) {
		DisparoFuego disparo = miFabrica.crearDisparoFuego(m.getX()-m.getAncho(), m.getY()+100, -1);
		nivelActual.agregarMovible(disparo);
		nivelActual.agregarElemento(disparo);
		disparo.setJuego(this);
		disparo.setNivel(nivelActual);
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

	public void generarCalabaza() {
		Random random = new Random();
		Calabaza  c = miFabrica.crearCalabaza(random.nextInt(100, 700), random.nextInt(100, 600));
		nivelActual.agregarMovible(c);
		nivelActual.agregarElemento(c);
		nivelActual.agregarEnemigo(c);
		c.setJuego(this);
		c.setNivel(nivelActual);
	}
	
	public void generarFantasma(int x, int y) {
		Fantasma f = miFabrica.crearFantasma(x, y);
		nivelActual.agregarMovible(f);
		nivelActual.agregarElemento(f);
		nivelActual.agregarEnemigo(f);
		f.setJuego(this);
		f.setNivel(nivelActual);
		nivelActual.aumentarCantIntangibles();
	}
	
	public void generarKamakichi(int x, int y) {
		Kamakichi k = miFabrica.crearKamakichi(x, y);
		nivelActual.agregarElemento(k);
		nivelActual.agregarMovible(k);
		nivelActual.agregarEnemigo(k);
		k.setJuego(this);
		k.setNivel(nivelActual);
	}
	public void generarMoghera(int x, int y) {
		prepararNivelMoghera();
		Moghera m = miFabrica.crearMoghera(x, y);
		nivelActual.agregarElemento(m);
		nivelActual.agregarMovible(m);
		nivelActual.agregarEnemigo(m);
		m.setJuego(this);
		m.setNivel(nivelActual);
	}

	public void prepararNivelMoghera() {
		PlataformaEstatica p = miFabrica.crearPlataformaEstatica(0, 620);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(230, 620);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(460, 620);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(690, 620);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(630, 370);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(0,  500);
		setearAPlataforma(p);
		p= miFabrica.crearPlataformaEstatica(200, 380);
		setearAPlataforma(p);
		p=miFabrica.crearPlataformaEstatica(0, 260);
		setearAPlataforma(p);
		Pared pa = miFabrica.crearPared(0, 40);
		setearAPared(pa);
		pa= miFabrica.crearPared(767, 40);
		setearAPared(pa);
		
	}
	
	public void setearAPlataforma(PlataformaEstatica p) {
		nivelActual.agregarElemento(p);
		p.setJuego(this);
		p.setNivel(nivelActual);
	}
	public void setearAPared(Pared p) {
		nivelActual.agregarElemento(p);
		p.setJuego(this);
		p.setNivel(nivelActual);
	}

	@Override
	public void desactivarJefes() {
		nivelActual.setdeboGenerarJefe(false);
	}
}