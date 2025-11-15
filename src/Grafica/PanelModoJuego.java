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
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoModoJuego.png")));
		imagenFondo.setBounds(0, 0, 800, 700);
		
		botonSupervivencia = new JButton ();
		botonSupervivencia.setBounds(140, 577, 520, 40);
		botonClasico = new JButton ();
		botonClasico.setBounds(255, 455, 290, 40);
		botonContrarreloj = new JButton();
		botonContrarreloj.setBounds(190, 515, 440, 40);
		
		oyenteClasico oyenteBotonClasico = new oyenteClasico();
		botonClasico.addActionListener(oyenteBotonClasico);
		
		oyenteContrarreloj oyenteBotonContrarreloj = new oyenteContrarreloj();
		botonContrarreloj.addActionListener(oyenteBotonContrarreloj);
		
		oyenteSupervivencia oyenteBotonSupervivencia = new oyenteSupervivencia();
		botonSupervivencia.addActionListener(oyenteBotonSupervivencia);
		this.add(botonClasico);
		
		botonClasico.setOpaque(false);
		botonClasico.setBorderPainted(false);
		botonClasico.setContentAreaFilled(false);
		
		this.add(botonContrarreloj);
		
		botonContrarreloj.setOpaque(false);
		botonContrarreloj.setBorderPainted(false);
		botonContrarreloj.setContentAreaFilled(false);
		
		this.add(botonSupervivencia);
		
		botonSupervivencia.setOpaque(false);
		botonSupervivencia.setBorderPainted(false);
		botonSupervivencia.setContentAreaFilled(false);
		
		this.add(imagenFondo);
		
		this.setSonido("botones.wav");
	}
	
	private class oyenteClasico implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			PanelModoJuego.this.reproducirSonidoPanel();
			ModoDeJuego modo = new Clasico();
			controladorVistas.configuracionPanelNivel();
			controladorVistas.setModoJuego(modo);
			controladorVistas.iniciarJuego();
		}
	}
		
	private class oyenteContrarreloj implements ActionListener{
			@Override
			public void actionPerformed(ActionEvent e) {
				PanelModoJuego.this.reproducirSonidoPanel();
				ModoDeJuego modo = new Contrareloj();
				controladorVistas.configuracionPanelNivel();
				controladorVistas.setModoJuego(modo);
				controladorVistas.iniciarJuego();
				controladorVistas.desactivarJefes();
				controladorVistas.setContrareloj();
			}
	}
	
	private class oyenteSupervivencia implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			PanelModoJuego.this.reproducirSonidoPanel();
			ModoDeJuego modo = new Supervivencia();
			controladorVistas.configuracionPanelNivel();
			controladorVistas.setModoJuego(modo);
			controladorVistas.iniciarJuego();
			controladorVistas.desactivarJefes();
		}
	}
}