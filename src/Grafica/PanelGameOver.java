package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import Juego.Sonido;

public class PanelGameOver extends PanelVista{
	protected JButton botonVolver;
	protected JLabel imagenFondo;
	public  PanelGameOver(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		//Fondo de pantalla de game over
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoGameOver.jpg")));
		imagenFondo.setBounds(0, 0, 800, 700);
		//boton invisible
		botonVolver= new JButton();
		botonVolver.setBounds(310, 618, 180, 40);
		//agregar oyentes
		OyenteBotonVolver oyenteBotonVolver= new OyenteBotonVolver();
		botonVolver.addActionListener(oyenteBotonVolver);
		//Añado los botones antes del fondo para que queden arriba.
		this.add(botonVolver);
		// Configuración para hacerlo invisible
		botonVolver.setOpaque(false);
		botonVolver.setBorderPainted(false);
		botonVolver.setContentAreaFilled(false);
		this.add(imagenFondo);		
		//sonido
		this.setSonido("gameOver.wav");
	}
	
	private class OyenteBotonVolver implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.configuracionPanelNivel();
			controladorVistas.mostrarPanelPrincipal();
		}
	}
}
