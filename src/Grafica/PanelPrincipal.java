package Grafica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

@SuppressWarnings("serial")
public class PanelPrincipal extends PanelVista{
	
		protected JButton botonIniciar;
		protected JButton botonVerPuntajes;
		protected JLabel imagenFondo;
		
	public PanelPrincipal(ControladorVistas controladorVistas) { // 
		super(controladorVistas);
		
		// sugerencia del chat para usar posicionesabsolutas
		setLayout(null); 
		
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoEmpezar.png")));
		imagenFondo.setBounds(0, 0, 800, 700);
		
		botonIniciar = new JButton();
		botonIniciar.setBounds(260, 495, 290, 40);
		
		botonVerPuntajes = new JButton();
		botonVerPuntajes.setBounds(200, 575, 420, 45);
		
		//Agregar oyentes
		oyenteBotonIniciar oyenteBotonIniciar = new oyenteBotonIniciar();
		botonIniciar.addActionListener(oyenteBotonIniciar);
		
		oyenteBotonVerPuntajes oyenteBotonVerPuntajes = new oyenteBotonVerPuntajes();
		botonVerPuntajes.addActionListener(oyenteBotonVerPuntajes);
		
		
		//Añado los botones antes del fondo para que queden arriba.
		this.add(botonIniciar); 
		botonIniciar.setOpaque(false);
		botonIniciar.setBorderPainted(false);
		botonIniciar.setContentAreaFilled(false);
		this.add(botonVerPuntajes);
		botonVerPuntajes.setOpaque(false);
		botonVerPuntajes.setBorderPainted(false);
		botonVerPuntajes.setContentAreaFilled(false);
		this.add(imagenFondo);
		
	}
	
	private class oyenteBotonIniciar implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.mostrarPanelDominio();;
			
		}
	}
	
	private class oyenteBotonVerPuntajes implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.mostrarPanelPuntaje();;
			
		}
	}


}