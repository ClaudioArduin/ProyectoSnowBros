package Grafica;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class PanelGameOver extends PanelVista{
	JButton botonVolver;
	JLabel imagenFondo;
	protected PanelGameOver(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setLayout(null); 
		imagenFondo = new JLabel(new ImageIcon(getClass().getResource("/Recursos/fondoGameOver.jpg")));
		imagenFondo.setBounds(0, 0, 800, 700);
		botonVolver= new JButton();
	}
}
