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
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondo.jpg")));
		imagenFondo.setBounds(0, 0, 800, 600);
		
		botonDominioAlternativo = new JButton ("Alternativo");
		botonDominioAlternativo.setBounds(330, 150, 140, 40);
		botonDominioClasico = new JButton ("Clasico");
		botonDominioClasico.setBounds(480, 150, 140, 40);
		
		oyenteBotonClasico oyenteBotonClasico = new oyenteBotonClasico();
		botonDominioClasico.addActionListener(oyenteBotonClasico);
		
		oyenteBotonAlternativo oyenteBotonAlternativo = new oyenteBotonAlternativo();
		botonDominioAlternativo.addActionListener(oyenteBotonAlternativo);
		
		this.add(imagenFondo);
		this.add(botonDominioAlternativo);
		this.add(botonDominioClasico);

	}
	
	private class oyenteBotonClasico implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.setDominio(1);
			controladorVistas.mostrarPanelModoJuego();
			
		}
	}

	private class oyenteBotonAlternativo implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.setDominio(2);;
			
		}
	}


}
