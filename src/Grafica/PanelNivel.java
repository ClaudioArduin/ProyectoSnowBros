package Grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.io.InputStream;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Juego.ElementoJuego;
import Juego.ElementoLogico;
import Juego.Nivel;
import Personajes.Bro;

public class PanelNivel extends PanelVista implements java.awt.event.KeyListener { 

	protected JLabel imagenFondoNivel, labelVida;
	protected JPanel panelInfo;
	protected int vidas = 3, puntaje = 0000000000, velocidad = 8;
	
	public PanelNivel(ControladorVistas controladorVistas) { 
		super(controladorVistas); 
		
		imagenFondoNivel = new JLabel(new ImageIcon(getClass().getResource("/Recursos/FondoNivel.png")));
		imagenFondoNivel.setBounds(0, 0, 800, 700);
		setLayout(new BorderLayout());
		this.setFocusable(true);
		this.requestFocusInWindow();
		addKeyListener(this);
		this.add(imagenFondoNivel, BorderLayout.CENTER);
		configurarPanelInfo();
		
	}
	
	private void configurarPanelInfo(){
		panelInfo = new JPanel();
		Font pixelFont = FontLoader.loadPixelFont(36f);
		panelInfo.setBackground(Color.black);
		panelInfo.setPreferredSize(new Dimension(800, 50));
		panelInfo.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 0));
		//controladorVistas.getControlador().
		labelVida = new JLabel("Vidas        "+vidas+"       Puntaje        "+puntaje+"       Velocidad        "+velocidad);
		labelVida.setFont(pixelFont);
		labelVida.setForeground(Color.white);
		panelInfo.add(labelVida);
		this.add(panelInfo, BorderLayout.NORTH);
	}
	
	public Observer incorporarElemento(ElementoLogico elementoLogico) {
		ObserverGrafico observerGrafico = new ObserverGrafico(elementoLogico);
		observerGrafico.setBounds(elementoLogico.getX(), elementoLogico.getY(), 600, 300);
		imagenFondoNivel.add(observerGrafico);	
		return observerGrafico;
	
	}
	public void keyPressed(KeyEvent e) {
	    int key = e.getKeyCode();
	    if (key == KeyEvent.VK_A) controladorVistas.getControlador().setMoviendoIzquierda(true);
	    if (key == KeyEvent.VK_D) controladorVistas.getControlador().setMoviendoDerecha(true);
	    if (key == KeyEvent.VK_SPACE) controladorVistas.getControlador().setSaltando(true);
	}


	public void keyReleased(KeyEvent e) {
	    int key = e.getKeyCode();
	    if (key == KeyEvent.VK_A) controladorVistas.getControlador().setMoviendoIzquierda(false);
	    if (key == KeyEvent.VK_D) controladorVistas.getControlador().setMoviendoDerecha(false);
	    if (key == KeyEvent.VK_SPACE) controladorVistas.getControlador().setSaltando(false);
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	public void setVida(int v) {
		vidas = v;
		actualizarPanelInfo();
	}
	
	public void setPuntaje(int p) {
		puntaje = p;
		actualizarPanelInfo();
	}
	
	public void setVelocidad(int v) {
		velocidad= v;
		actualizarPanelInfo();
	}
	public void actualizarPanelInfo() {
        String nuevoTexto = ("Vidas        "+vidas+"       Puntaje        "+puntaje+"       Velocidad        "+velocidad);
        
        labelVida.setText(nuevoTexto);
	}
	
	public void eliminarme(ElementoJuego elemento) {
		imagenFondoNivel.remove((Component)elemento.getObserver());
		imagenFondoNivel.repaint();
	}
	
	private class FontLoader {

	    public static Font loadPixelFont(float size){
	    	try {
	            // 1. Obtener el InputStream del recurso (misma técnica que la imagen)
	            InputStream is = FontLoader.class.getResourceAsStream("/Recursos/ARCADECLASSIC.TTF");
	            
	            if (is == null) {
	                System.err.println("Error: Archivo de fuente no encontrado en /Recursos/ARCADECLASSIC.TTF");
	                return new Font("Monospaced", Font.PLAIN, (int) size); // Fuente de respaldo
	            }

	            // 2. Crear la fuente a partir del InputStream
	            Font baseFont = Font.createFont(Font.TRUETYPE_FONT, is);
	            
	            // 3. Crear una nueva fuente a un tamaño específico
	            return baseFont.deriveFont(Font.PLAIN, size);

	        } catch (IOException | FontFormatException e) {
	            e.printStackTrace();
	            // Retornar una fuente de respaldo en caso de error
	            return new Font("Monospaced", Font.PLAIN, (int) size);
	        }
	    }
	}
}