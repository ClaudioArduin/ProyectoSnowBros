package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;



public class PanelDominio extends PanelVista {
	
	JButton botonDominioClasico;
	JButton botonDominioAlternativo;
	JLabel imagenFondo;

	protected PanelDominio(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoDominio.png")));
		imagenFondo.setBounds(0, 0, 800, 700);
		
		botonDominioAlternativo = new JButton ();
		botonDominioAlternativo.setBounds(195, 575, 430, 40);
		botonDominioClasico = new JButton ();
		botonDominioClasico.setBounds(260, 495, 290, 40);
		
		oyenteBotonClasico oyenteBotonClasico = new oyenteBotonClasico();
		botonDominioClasico.addActionListener(oyenteBotonClasico);

		botonDominioClasico.setOpaque(false);
		botonDominioClasico.setBorderPainted(false);
		botonDominioClasico.setContentAreaFilled(false);
		
		oyenteBotonAlternativo oyenteBotonAlternativo = new oyenteBotonAlternativo();
		botonDominioAlternativo.addActionListener(oyenteBotonAlternativo);
		
		this.add(botonDominioAlternativo);
		botonDominioAlternativo.setOpaque(false);
		botonDominioAlternativo.setBorderPainted(false);
		botonDominioAlternativo.setContentAreaFilled(false);
		
		this.add(botonDominioClasico);
		this.add(imagenFondo);
		
		this.setSonido("botones.wav");

	}
	
	private class oyenteBotonClasico implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			PanelDominio.this.reproducirSonidoPanel();
			controladorVistas.setDominio(1);
			controladorVistas.mostrarPanelModoJuego();
			
		}
	}

	private class oyenteBotonAlternativo implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			PanelDominio.this.reproducirSonidoPanel();
			controladorVistas.setDominio(2);
			controladorVistas.mostrarPanelModoJuego();
		}
	}


}
