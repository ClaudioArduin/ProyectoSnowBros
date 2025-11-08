package Grafica;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.InputStream;
import java.util.LinkedList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import Juego.Ranking;
import Juego.Score;

@SuppressWarnings("serial")
public class PanelPuntaje extends PanelVista{
	
	protected JTextArea areaRankings;
	protected JButton botonVolver;
	protected JButton botonClasico;
	protected JButton botonSupervivencia;
	protected JButton botonContrareloj;
	protected JLabel imagenFondo;
	
	protected PanelPuntaje(ControladorVistas controladorVistas){
		super(controladorVistas);
		this.setLayout(null);
		
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoPanelPuntajeV.jpg")));
		imagenFondo.setBounds(0, 0, 800, 700);
		this.add(imagenFondo);
		
		areaRankings = new JTextArea();
		areaRankings.setEditable(false);
		areaRankings.setOpaque(false);
		
		try {
		InputStream is = getClass().getResourceAsStream("/Recursos/ARCADECLASSIC.TTF");
	    Font fuenteBase = Font.createFont(Font.TRUETYPE_FONT, is);
	    Font fuenteArcade = fuenteBase.deriveFont(20f);
	    areaRankings.setFont(fuenteArcade);

		} catch (Exception e) {
		    e.printStackTrace();
		    areaRankings.setFont(new Font("Monospaced", Font.BOLD, 18));
		}
	    
	
		JScrollPane scrollPane = new JScrollPane(areaRankings);
		scrollPane.setBounds(50, 30, 700, 300);
		scrollPane.getViewport().setBackground(Color.BLACK);
		areaRankings.setBackground(Color.BLACK); 
		areaRankings.setForeground(Color.WHITE);
		
		botonSupervivencia = new JButton ();
		botonSupervivencia.setBounds(140, 585, 520, 40);
		botonClasico = new JButton ();
		botonClasico.setBounds(180, 435, 440, 40);
		botonContrareloj = new JButton();
		botonContrareloj.setBounds(140, 505, 520, 40);
		botonVolver = new JButton();
		botonVolver.setBounds(260, 375, 280, 40);
		
		
		this.add(scrollPane, BorderLayout.CENTER); 
		
		OyenteClasico oyenteBotonClasico = new OyenteClasico();
		botonClasico.addActionListener(oyenteBotonClasico);
		
		OyenteContrareloj oyenteBotonContrarreloj = new OyenteContrareloj();
		botonContrareloj.addActionListener(oyenteBotonContrarreloj);
		
		OyenteSupervivencia oyenteBotonSupervivencia = new OyenteSupervivencia();
		botonSupervivencia.addActionListener(oyenteBotonSupervivencia);
		
		OyenteBotonVolver oyenteBotonVolver = new OyenteBotonVolver();
		botonVolver.addActionListener(oyenteBotonVolver);
		
		this.add(botonClasico);
		
		botonClasico.setOpaque(false);
		botonClasico.setBorderPainted(false);
		botonClasico.setContentAreaFilled(false);
		
		this.add(botonContrareloj);
		
		botonContrareloj.setOpaque(false);
		botonContrareloj.setBorderPainted(false);
		botonContrareloj.setContentAreaFilled(false);
		
		this.add(botonSupervivencia);
		
		botonSupervivencia.setOpaque(false);
		botonSupervivencia.setBorderPainted(false);
		botonSupervivencia.setContentAreaFilled(false);
		
		this.add(botonVolver);
		
		botonVolver.setOpaque(false);
		botonVolver.setBorderPainted(false);
		botonVolver.setContentAreaFilled(false);
		
		this.setSonido("botones.wav");
		
	}
	
	private void actualizarVista(Ranking r, String modo) {
		areaRankings.setText("RANKING " + modo.toUpperCase() + " \n\n");
		
		LinkedList<Score> lista = r.obtenerRanking(); 
		if (lista.isEmpty()) {
			areaRankings.append("Aún no hay puntajes en este modo.");
		} else {
			int pos = 1;
			for (Score s : lista) {
				areaRankings.append(pos + "     " + s.toString() + "\n");
				pos++;
			}
		}
		areaRankings.setCaretPosition(0);
	}
	
	private class OyenteClasico implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			PanelPuntaje.this.reproducirSonidoPanel();
			ControladorJuego juego = controladorVistas.getControlador();
			Ranking r = juego.getRankingClasico();
			actualizarVista(r, " Clasico");
		}
	}
	
	private class OyenteContrareloj implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			PanelPuntaje.this.reproducirSonidoPanel();
			ControladorJuego juego = controladorVistas.getControlador();
			Ranking r = juego.getRankingContrareloj();
			actualizarVista(r, " Contrareloj");
		}
	}
	
	private class OyenteSupervivencia implements ActionListener{
		public void actionPerformed(ActionEvent e) {
			PanelPuntaje.this.reproducirSonidoPanel();
			ControladorJuego juego = controladorVistas.getControlador();
			Ranking r = juego.getRankingSupervivencia();
			actualizarVista(r, " Supervivencia");
		}
	}
	
	private class OyenteBotonVolver implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			PanelPuntaje.this.reproducirSonidoPanel();
			controladorVistas.mostrarPanelPrincipal();
		}
	}
	
}