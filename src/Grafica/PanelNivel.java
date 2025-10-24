package Grafica;

import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Juego.ElementoLogico;
import Juego.Nivel;
import Personajes.Bro;

public class PanelNivel extends PanelVista implements java.awt.event.KeyListener { 

	protected JLabel imagenFondoNivel;
	
	public PanelNivel(ControladorVistas controladorVistas) { 
		super(controladorVistas); 
		
		imagenFondoNivel = new JLabel(new ImageIcon(getClass().getResource("/Recursos/FondoNivel.png")));
		imagenFondoNivel.setBounds(0, 0, 800, 700);
		setLayout(null);
		this.setFocusable(true);
		this.requestFocusInWindow();
		addKeyListener(this);
		this.add(imagenFondoNivel);
		
		
	}
	public Observer incorporarElemento(ElementoLogico elementoLogico) {
		ObserverGrafico observerGrafico = new ObserverGrafico(elementoLogico);
		observerGrafico.setBounds(elementoLogico.getX(), elementoLogico.getY(), 600, 300);
		imagenFondoNivel.add(observerGrafico);	
		return observerGrafico;
	
	}
	public void keyPressed(KeyEvent e) {
	    int key = e.getKeyCode(); 
	    if (key == KeyEvent.VK_W) controladorVistas.getControlador().setMoviendoArriba(true);
	    if (key == KeyEvent.VK_S) controladorVistas.getControlador().setMoviendoAbajo(true);
	    if (key == KeyEvent.VK_A) controladorVistas.getControlador().setMoviendoIzquierda(true);
	    if (key == KeyEvent.VK_D) controladorVistas.getControlador().setMoviendoDerecha(true);
	}


	public void keyReleased(KeyEvent e) {
	    int key = e.getKeyCode();
	    if (key == KeyEvent.VK_W) controladorVistas.getControlador().setMoviendoArriba(false);
	    if (key == KeyEvent.VK_S) controladorVistas.getControlador().setMoviendoAbajo(false);
	    if (key == KeyEvent.VK_A) controladorVistas.getControlador().setMoviendoIzquierda(false);
	    if (key == KeyEvent.VK_D) controladorVistas.getControlador().setMoviendoDerecha(false);
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	
 
	 
}

