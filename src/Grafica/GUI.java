package Grafica;
import javax.swing.JFrame;

import Juego.ElementoJuego;
import Juego.ElementoLogico;
import Juego.ModoDeJuego;

public class GUI implements ControladorGrafica, ControladorVistas{
	//atributos
	protected JFrame ventana;
	protected ControladorJuego miControladorJuego;
	protected PanelVista panelPuntaje;
	protected PanelVista panelPrincipal;
	protected PanelNivel panelNivel;
	protected PanelVista panelDominio;
	protected PanelVista panelModoJuego;
	protected PanelVista panelGameOver;
	protected PanelGanar panelGanar;
	//constructor
	public GUI(ControladorJuego miJuego) {
		miControladorJuego = miJuego;
		panelPuntaje = new PanelPuntaje(this);
		panelPrincipal = new PanelPrincipal(this);
		panelNivel = new PanelNivel(this);
		panelDominio = new PanelDominio(this);
		panelModoJuego = new PanelModoJuego(this);
		panelGameOver= new PanelGameOver(this);
		panelGanar = new PanelGanar(this);
		ventana = new JFrame("Snow Bros");
		registrarOyenteVentana();
	}
	//metodos
	public void configurarVentana() {
		
		ventana.setSize(800,700);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null);
		ventana.setLayout(null);

	    
	    panelPuntaje.setBounds(0, 0, 800, 700);
	    panelPrincipal.setBounds(0, 0, 800, 700);
	    panelNivel.setBounds(0, 0, 800, 700);
	    panelDominio.setBounds(0, 0, 800, 700);
	    panelModoJuego.setBounds(0, 0, 800, 700);
	    panelGameOver.setBounds(0,0,800,700);
	    panelGanar.setBounds(0,0,800,700);
	    
	    ventana.add(panelGameOver);
		ventana.add(panelModoJuego);
		ventana.add(panelPrincipal);
		ventana.add(panelPuntaje);
		ventana.add(panelDominio);
		ventana.add(panelNivel);
		ventana.add(panelGanar);
		
		panelPuntaje.setVisible(false);
	    panelNivel.setVisible(false);
	    panelDominio.setVisible(false);
	    panelModoJuego.setVisible(false);
	    panelGameOver.setVisible(false);
	    panelGanar.setVisible(false);
	    
		ventana.setVisible(true);
		mostrarPanelPrincipal();
		refrescar();
	}
	//mostrar paneles
	public void mostrarPanelNivel() {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
		panelGameOver.setVisible(false);
        panelNivel.setVisible(true);
        panelNivel.requestFocusInWindow(); 
        refrescar();
    }

	@Override
	public void mostrarPanelPrincipal() {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelPrincipal.setVisible(true);
        panelGanar.setVisible(false);
		refrescar();
	}

	@Override
	public void mostrarPanelPuntaje() {
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelPuntaje.setVisible(true);
        panelGanar.setVisible(false);
		refrescar();
	}
 
	@Override
	public void mostrarPanelDominio() {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(true);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelGanar.setVisible(false);
		refrescar();
	}

	@Override
	public void mostrarPanelModoJuego() {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(true);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelGanar.setVisible(false);
		refrescar();
	}
	@Override
	public void mostrarPanelGameOver() {
		// TODO Auto-generated method stub
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(true);
        panelGanar.setVisible(false);
        panelGameOver.reproducirSonidoPanel();
        refrescar();
	}
	
	@Override
	public void mostrarPanelGanar() {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelGanar.setVisible(true);
        refrescar();
		
	}
	//setters
	@Override
	public void setDominio(int dominio) {
		miControladorJuego.setDominio(dominio);
		refrescar();
	}
	
	@Override
	public void setModoJuego(ModoDeJuego modo) {
		miControladorJuego.setModoJuego(modo);
		refrescar();
		
	}
	
	public void setVida(int v) { 
		panelNivel.setVida(v);	
	}
	
	public void setPuntaje(int p) {
		panelNivel.setPuntaje(p);
	}
	
	public void setVelocidad(int v) {
		panelNivel.setVelocidad(v);
	}
	//getters
	public ControladorJuego getControlador() {
		return miControladorJuego;
	}
	//registrar
	@Override
	public void registrarControladorJuego() {
		refrescar();
	}
	
	@Override
	public void registrarElemento(ElementoLogico elementoLogico) {
		panelNivel.incorporarElemento(elementoLogico);
		panelNivel.repaint();
		refrescar();
	}
	
	public void registrarOyenteVentana() {
		panelNivel.setFocusable(true); // muy importante para que reciba teclas
		panelNivel.requestFocusInWindow(); // enfoca el panel
	}
	
	public void iniciarJuego() {
		miControladorJuego.generarNivelUno();
		refrescar();
	}
	
	public void refrescar() {
		ventana.revalidate();
		ventana.repaint();
	}
	
	public void repintarPanel() {
		panelNivel.repaint();
	}

	@Override
	public void eliminarme(ElementoJuego elemento) {
		panelNivel.eliminarme(elemento);
	}
	
	public void configuracionPanelNivel() {
		panelNivel = new PanelNivel(this);
		panelNivel.setBounds(0, 0, 800, 700);
		ventana.add(panelNivel);
        panelNivel.setVisible(false);
		refrescar();
	}	
	
	public void limpiarPanelNivel() {
	    panelNivel.limpiarElementos();
	}
}
