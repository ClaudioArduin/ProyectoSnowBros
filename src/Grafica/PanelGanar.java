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
	protected ModoDeJuego modoDeJuego;
	protected boolean mostrarVerPuntajes;
	
	public PanelGanar(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoGanar.png")));
		imagenFondo.setBounds(0, 0, 800, 700);

		this.add(imagenFondo);	
		
		botonVolver= new JButton();
		botonVolver.setBounds(280, 535, 300, 30);
		
		botonVerPuntajes = new JButton("ver puntajes");
		botonVerPuntajes.setBounds(200, 575, 420, 45);
		
		OyenteBotonVerPuntajes oyenteBotonVerPuntajes= new OyenteBotonVerPuntajes();
		botonVerPuntajes.addActionListener(oyenteBotonVerPuntajes);
		
		OyenteBotonVolver oyenteBotonVolver= new OyenteBotonVolver();
		botonVolver.addActionListener(oyenteBotonVolver);
		
		this.add(botonVolver);
		
		botonVolver.setOpaque(false);
		botonVolver.setBorderPainted(false);
		botonVolver.setContentAreaFilled(false);
		
		this.add(botonVerPuntajes);
		
		
		
		this.setSonido("ganar.wav");
	}
	
	
	private class OyenteBotonVolver implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			//controladorVistas.configuracionPanelNivel();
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
		modoDeJuego = modoJuego;
		
	}
	public void mostrarVerPuntajes(boolean b) {
		mostrarVerPuntajes = b;

		botonVerPuntajes.setVisible(mostrarVerPuntajes);

		System.out.println("llegue");

		System.out.println(b);
	}
}