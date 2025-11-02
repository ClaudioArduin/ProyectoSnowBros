package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;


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
		
		botonVerPuntajes = new JButton();
		botonVerPuntajes.setBounds(200, 575, 420, 45); //ni idea las coordenadas todavia
		
		OyenteBotonVolver oyenteBotonVolver= new OyenteBotonVolver();
		botonVolver.addActionListener(oyenteBotonVolver);
		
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
			// TODO Auto-generated method stub
			//cuando tengamos el panel hay que poner:
			//controladorVistas.mostrarPanelPuntajes()
		}
		
	}
}