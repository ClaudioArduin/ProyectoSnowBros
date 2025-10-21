package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Juego.*;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;


public class PanelModoJuego extends PanelVista{
	protected JButton botonSupervivencia;
	protected JButton botonClasico;
	protected JButton botonContrarreloj;
	protected JLabel imagenFondo;

	protected PanelModoJuego(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondo.jpg")));
		imagenFondo.setBounds(0, 0, 800, 600);
		
		botonSupervivencia = new JButton ("Supervivencia");
		botonSupervivencia.setBounds(330, 150, 140, 40);
		botonClasico = new JButton ("Clasico");
		botonClasico.setBounds(480, 150, 140, 40);
		botonContrarreloj = new JButton("Contrarreloj");
		botonContrarreloj.setBounds(220, 150, 140, 40);
		
		oyenteClasico oyenteBotonClasico = new oyenteClasico();
		botonClasico.addActionListener(oyenteBotonClasico);
		
		oyenteContrarreloj oyenteBotonContrarreloj = new oyenteContrarreloj();
		botonContrarreloj.addActionListener(oyenteBotonContrarreloj);
		
		oyenteSupervivencia oyenteBotonSupervivencia = new oyenteSupervivencia();
		botonSupervivencia.addActionListener(oyenteBotonSupervivencia);
		this.add(imagenFondo);
		this.add(botonClasico);
		this.add(botonContrarreloj);
		this.add(botonSupervivencia);

	}
	
	private class oyenteClasico implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			ModoDeJuego modo = new Clasico();
			controladorVistas.setModoJuego(modo);
			controladorVistas.iniciarJuego();
		}
	}
		
	private class oyenteContrarreloj implements ActionListener{
			@Override
			public void actionPerformed(ActionEvent e) {
				
				
			}
	}
	
	private class oyenteSupervivencia implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
		
			
		}
}

}
