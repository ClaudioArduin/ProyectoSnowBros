package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Juego.ModoDeJuego;


public class PanelGanar extends PanelVista{
	
	protected JButton botonVolver;
	protected JLabel imagenFondo;
	protected JButton botonVerPuntajes;
	
	public PanelGanar(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoGanar.png")));
		imagenFondo.setBounds(0, 0, 800, 700);
		
		botonVolver= new JButton();
		botonVolver.setBounds(310, 618, 180, 40);
		
		botonVerPuntajes = new JButton("ver puntajes");
		botonVerPuntajes.setBounds(200, 575, 420, 45); //ni idea las coordenadas todavia
		
		OyenteBotonVerPuntajes oyenteBotonVerPuntajes= new OyenteBotonVerPuntajes();
		botonVolver.addActionListener(oyenteBotonVerPuntajes);
		
		OyenteBotonVolver oyenteBotonVolver= new OyenteBotonVolver();
		botonVerPuntajes.addActionListener(oyenteBotonVolver);
		
		this.add(botonVolver);
		
		botonVolver.setOpaque(false);
		botonVolver.setBorderPainted(false);
		botonVolver.setContentAreaFilled(false);
		this.add(imagenFondo);		
	}
	
	
	private class OyenteBotonVolver implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.configuracionPanelNivel();
			controladorVistas.mostrarPanelPrincipal();
		}
	}
	private class OyenteBotonVerPuntajes implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.mostrarPanelPuntaje();
		}
		
	}
	public void setModoDeJuego(ModoDeJuego modoJuego) {
		// verrrrrrrrrrrr
		
	}
}