package Grafica;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Juego.ElementoJuego;
import Juego.ModoDeJuego;
import Juego.Ranking;

public class GUI implements ControladorGrafica, ControladorVistas{
	//atributos
	protected JFrame ventana;
	protected ControladorJuego miControladorJuego;
	protected PanelPuntaje panelPuntaje;
	protected PanelPrincipal panelPrincipal;
	protected PanelNivel panelNivel;
	protected PanelDominio panelDominio;
	protected PanelModoJuego panelModoJuego;
	protected PanelGameOver panelGameOver;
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

	public void configurarVentana() {
		ventana.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				cierreDeJuego();
			}
		});
		
		ventana.setSize(800,700);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setLocationRelativeTo(null);
		ventana.setLayout(null);
		
		configurarPanelNivel();
		configurarPanelPrincipal();
		configurarPanelPuntaje();
		configurarPanelDominio();
		configurarPanelModoJuego();
		configurarPanelGameOver();
		configurarPanelGanar();
	   
		ventana.setVisible(true);
		mostrarPanelPrincipal();
		refrescar();
	}
	public void configurarPanelNivel() {
		 panelNivel.setBounds(0, 0, 800, 700);
		 ventana.add(panelNivel);
		 panelNivel.setVisible(false);
    }

	
	public void configurarPanelPrincipal() {
		 panelPrincipal.setBounds(0, 0, 800, 700);
		 ventana.add(panelPrincipal);
	}

	public void configurarPanelPuntaje() {
		panelPuntaje.setBounds(0, 0, 800, 700);
		ventana.add(panelPuntaje);
		panelPuntaje.setVisible(false);
	}
 
	public void configurarPanelDominio() {
		panelDominio.setBounds(0, 0, 800, 700);
		ventana.add(panelDominio);
		panelDominio.setVisible(false);
	}

	public void configurarPanelModoJuego() {
		panelModoJuego.setBounds(0, 0, 800, 700);
		ventana.add(panelModoJuego);
		panelModoJuego.setVisible(false);
	}

	public void configurarPanelGameOver() {
		 panelGameOver.setBounds(0,0,800,700);
		 ventana.add(panelGameOver);
		 panelGameOver.setVisible(false);
	}

	public void configurarPanelGanar() {
		 panelGanar.setBounds(0,0,800,700);
		 ventana.add(panelGanar);
		 panelGanar.setVisible(false);
	}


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
	public void mostrarPanelGanar(boolean b) {
		panelPuntaje.setVisible(false);
	    panelDominio.setVisible(false);
	    panelPrincipal.setVisible(false);
		panelModoJuego.setVisible(false);
        panelNivel.setVisible(false);
        panelGameOver.setVisible(false);
        panelGanar.setVisible(true);
        panelGanar.mostrarVerPuntajes(b);
        panelGanar.reproducirSonidoPanel();
        refrescar();
		
	}

	@Override
	public void setDominio(int dominio) {
		miControladorJuego.setDominio(dominio);
		refrescar();
	}
	
	@Override
	public void setModoJuego(ModoDeJuego modo) {
		miControladorJuego.setModoJuego(modo);
        panelGanar.setModoDeJuego(getModoJuego());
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
	
	public void setDanio(int d) {
		panelNivel.setDanio(d);
	}
	//getters
	public ControladorJuego getControlador() {
		return miControladorJuego;
	}
	
	public ModoDeJuego getModoJuego() {
		return miControladorJuego.getModoJuego();
	}
	
	public Ranking getArchivoRanking() {
		return getModoJuego().obtenerRanking();
	}

	@Override
	public void registrarControladorJuego() {
		refrescar();
	}
	
	@Override
	public void registrarElemento(ElementoJuego elementoLogico) {
		panelNivel.incorporarElemento(elementoLogico);
		panelNivel.repaint();
		refrescar();
	}
	
	public void registrarOyenteVentana() {
		panelNivel.setFocusable(true);
		panelNivel.requestFocusInWindow();
	}
	
	public void iniciarJuego() {
		String nombre = JOptionPane.showInputDialog(
		        ventana,                     
		        "Ingresá tu nombre:",         
		        "Nuevo Jugador",               
		        JOptionPane.QUESTION_MESSAGE
		    );

		    if (nombre == null || nombre.trim().isEmpty()) {
		        nombre = "Player1"; 
		    }

		    miControladorJuego.generarNivelUno();
		    miControladorJuego.setNombre(nombre);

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
		if (panelNivel != null) {
	        ventana.remove(panelNivel); 
	    }
	    panelNivel = new PanelNivel(this); 
	    panelNivel.setBounds(0, 0, 800, 700);
	    panelNivel.setVisible(false); 
	    ventana.add(panelNivel); 
	    
	    refrescar();
	}	
	
	public void limpiarPanelNivel() {
	    panelNivel.limpiarElementos();
	}
	
	public Ranking miRanking() {
		return getModoJuego().obtenerRanking();
	}
	
	private void cierreDeJuego() {
		escribirRanking("ranking_clasico.txt", miControladorJuego.getRankingClasico());
        escribirRanking("ranking_contrareloj.txt", miControladorJuego.getRankingContrareloj());
        escribirRanking("ranking_supervivencia.txt", miControladorJuego.getRankingSupervivencia());
	}
	
	private void escribirRanking(String nombreArchivo, Ranking ranking) {
        if (ranking == null) {
            System.err.println("Error: Se intentó guardar un ranking nulo en " + nombreArchivo);
            return;
        }
        
        try {
            FileOutputStream archivoAGuardar = new FileOutputStream(nombreArchivo);
            ObjectOutputStream objetoAGuardar = new ObjectOutputStream(archivoAGuardar);
            objetoAGuardar.writeObject(ranking);
            objetoAGuardar.flush();
            objetoAGuardar.close();
            System.out.println("Se guardó: " + nombreArchivo);
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
	@Override
	public void desactivarJefes() {
		miControladorJuego.desactivarJefes();
	}

	@Override
	public void setNumeroNivel(int i) {
		panelNivel.setNumeroNivel(i);
	}

	@Override
	public void actualizarTiempo() {
		panelNivel.actualizarTiempo();
	}

	@Override
	public void setContrareloj() {
		panelNivel.setContrareloj();
	}
	
}