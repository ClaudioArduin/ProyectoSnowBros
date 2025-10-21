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
		
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondo.jpg")));
		imagenFondo.setBounds(0, 0, 800, 600);
		
		botonIniciar = new JButton("Iniciar");
		botonIniciar.setBounds(330, 150, 140, 40);
		
		botonVerPuntajes = new JButton("Ver puntajes");
		botonVerPuntajes.setBounds(480, 150, 140, 40);
		
		//Agregar oyentes
		oyenteBotonIniciar oyenteBotonIniciar = new oyenteBotonIniciar();
		botonIniciar.addActionListener(oyenteBotonIniciar);
		
		
		//Añado los botones antes del fondo para que queden arriba.
		this.add(imagenFondo);
		this.add(botonIniciar);
		this.add(botonVerPuntajes);
		
	}
	
	private class oyenteBotonIniciar implements ActionListener{
		@Override
		public void actionPerformed(ActionEvent e) {
			controladorVistas.mostrarPanelDominio();;
			
		}
	}


}
