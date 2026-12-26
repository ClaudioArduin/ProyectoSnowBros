package Grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Juego.ElementoJuego;
import Juego.ElementoLogico;

public class PanelNivel extends PanelVista implements java.awt.event.KeyListener { 

	protected JLabel labelVida, labelDanio;
	protected Image imagenFondoNivel;
	protected JPanel panelInfo;
	protected boolean primerCiclo=true;
	protected int vidas = 3, puntaje = 0000000000, velocidad = 8, dano=1, minutos, segundos, contador;
	protected int numeroNivel;
	protected LinkedList<ElementoJuego> elementosADibujar;
	protected boolean contrareloj=false;
	
	public PanelNivel(ControladorVistas controladorVistas) { 
		super(controladorVistas); 
		elementosADibujar= new LinkedList<>();
		imagenFondoNivel = new ImageIcon(getClass().getResource("/Recursos/FondoNivel1.png")).getImage();
		setLayout(new BorderLayout()); 
		this.setFocusable(true);
		this.requestFocusInWindow();
		addKeyListener(this);
		configurarPanelInfo();
		
	}
	
	private void configurarPanelInfo(){
		panelInfo = new JPanel();
		Font pixelFont = FontLoader.loadPixelFont(32f);
		panelInfo.setBackground(Color.black);
		panelInfo.setPreferredSize(new Dimension(800, 50));
		panelInfo.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 0));
		if(!contrareloj) {
			labelVida = new JLabel("Vidas        "+vidas+"       Puntaje        "+puntaje+"     tiempo   "+minutos+"   "+segundos);
			labelDanio = new JLabel("dano            "+dano+"        Velocidad        "+velocidad+"        Nivel       "+numeroNivel);
		}
		else {
			String nuevoTexto = ("Vidas      "+vidas+"     Puntaje      "+puntaje+"               minutos      "+minutos+"     segundos      "+segundos); 
	        labelVida.setText(nuevoTexto);
	        nuevoTexto = ("dano            "+dano+"        Velocidad        "+velocidad+"        Nivel       "+numeroNivel);
	        labelDanio.setText(nuevoTexto);
		}
		labelVida.setFont(pixelFont);
		labelDanio.setFont(pixelFont);
		labelVida.setForeground(Color.white);
		labelDanio.setForeground(Color.WHITE);
		labelVida.setPreferredSize(new Dimension(800, 25));
		labelDanio.setPreferredSize(new Dimension(800,25));
		panelInfo.add(labelVida);
		panelInfo.add(labelDanio);
		this.add(panelInfo, BorderLayout.NORTH);
	}
	
	public void incorporarElemento(ElementoJuego elementoLogico) {
		synchronized (elementosADibujar) {
			this.elementosADibujar.add(elementoLogico);
		}
	}
	
	public void keyPressed(KeyEvent e) {
	    int key = e.getKeyCode();
	    if (key == KeyEvent.VK_A) getControladorJuego().setMoviendoIzquierda(true);
	    if (key == KeyEvent.VK_D) getControladorJuego().setMoviendoDerecha(true);
	    if (key == KeyEvent.VK_W) getControladorJuego().setSaltando(true);
	    if(key == KeyEvent.VK_SPACE) getControladorJuego().dispararNieve();
	}


	public void keyReleased(KeyEvent e) {
	    int key = e.getKeyCode();
	    if (key == KeyEvent.VK_A) getControladorJuego().setMoviendoIzquierda(false);
	    if (key == KeyEvent.VK_D) getControladorJuego().setMoviendoDerecha(false);
	    if (key == KeyEvent.VK_W) getControladorJuego().setSaltando(false);
	}
	@Override
	public void keyTyped(KeyEvent e) {}
	
	public void setVida(int v) {
		vidas = v;
		actualizarPanelInfo();
	}
	
	public void setPuntaje(int p) {
		puntaje = p;
		actualizarPanelInfo();
	}
	
	public void setNumeroNivel(int n) {
		numeroNivel = n;
		actualizarPanelInfo();
	}
	
	public void setVelocidad(int v) {
		velocidad= v;
		actualizarPanelInfo();
	}
	
	public void setDanio(int d) {
		dano=d;
		actualizarPanelInfo();
	}
	
	public ControladorJuego getControladorJuego() {
		return controladorVistas.getControlador();
	}
	
	public void actualizarPanelInfo() {
		if(!contrareloj) {
			String nuevoTexto = ("Vidas      "+vidas+"     Puntaje      "+puntaje+"               minutos      "+minutos+"     segundos      "+segundos); 
	        labelVida.setText(nuevoTexto);
	        nuevoTexto = ("dano            "+dano+"        Velocidad        "+velocidad+"        Nivel       "+numeroNivel);
	        labelDanio.setText(nuevoTexto);
		}
		else {
			String nuevoTexto = ("Vidas      "+vidas+"     Puntaje      "+puntaje+"     segundos      "+segundos);
			 labelVida.setText(nuevoTexto);
			 nuevoTexto = ("dano            "+dano+"        Velocidad        "+velocidad+"        Nivel       "+numeroNivel);
			 labelDanio.setText(nuevoTexto);
		}
	}
	
	
	public void eliminarme(ElementoJuego elemento) {
		synchronized (elementosADibujar) {
			elementosADibujar.remove(elemento);
		}
		this.repaint();
	}
	
	protected void paintComponent(Graphics g) { 
		super.paintComponent(g);
		LinkedList<ElementoJuego> copiaDeElementos; 
		synchronized (elementosADibujar) {
			copiaDeElementos = new LinkedList<>(elementosADibujar);
		}
		
		if(this.imagenFondoNivel !=null) {
			g.drawImage(this.imagenFondoNivel, 0, 0, this.getWidth(), this.getHeight(), null);
		}
		for (ElementoLogico elemento : copiaDeElementos) {
		    if (elemento == null) {
		        System.err.println("⚠️ elemento nulo en elementosADibujar");
		        continue;
		    }
		    if(!elemento.esInvisible()) continue;
		    if (elemento.getRopero() == null) {
		        System.err.println("⚠️ elemento sin ropero: " + elemento.getClass().getName());
		        continue;
		    }
		    Image spriteActual = elemento.getRopero().getRutaImagenActual();
		    if (spriteActual != null) {
		        g.drawImage(spriteActual, elemento.getX(), elemento.getY(), null);
		    }
		}
}
	
	private class FontLoader {

	    public static Font loadPixelFont(float size){
	    	try {
	            InputStream is = FontLoader.class.getResourceAsStream("/Recursos/ARCADECLASSIC.TTF");
	            
	            if (is == null) {
	                System.err.println("Error: Archivo de fuente no encontrado en /Recursos/ARCADECLASSIC.TTF");
	                return new Font("Monospaced", Font.PLAIN, (int) size); 
	            }

	            Font baseFont = Font.createFont(Font.TRUETYPE_FONT, is);
	            return baseFont.deriveFont(Font.PLAIN, size);

	        } catch (IOException | FontFormatException e) {
	            e.printStackTrace();
	            return new Font("Monospaced", Font.PLAIN, (int) size);
	        }
	    }
	}
	
	public void limpiarElementos() {
		synchronized (elementosADibujar) {
			elementosADibujar.clear();
		}
		primerCiclo=true;
	}

	public void actualizarTiempo() {
		if(!contrareloj) {
			contador++;
			if(contador==30) {
				contador=0;
				segundos++;
				actualizarPanelInfo();
			}
			if(segundos==60) {
				minutos++;
				segundos=0;
				actualizarPanelInfo();
			}
		}
		else {
			contador++;
			if(contador==30) {
				contador=0;
				segundos--;
				actualizarPanelInfo();
			}
		}
		
		
	}

	public void restarTiempo() {
		contador++;
		if(contador==30) {
			contador=0;
			segundos--;
			actualizarPanelInfo();
		}
	}
	public void actualizarPanelContrareloj() {
		String nuevoTexto = ("Vidas      "+vidas+"     Puntaje      "+puntaje+"     segundos      "+segundos);
		 labelVida.setText(nuevoTexto);
		 nuevoTexto = ("dano            "+dano+"        Velocidad        "+velocidad+"        Nivel       "+numeroNivel);
		 labelDanio.setText(nuevoTexto);
	}

	public void setContrareloj() {
		contrareloj=true;
		segundos=60;
	}
}