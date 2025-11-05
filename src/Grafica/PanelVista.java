package Grafica;

import javax.swing.JPanel;

import Juego.Sonido;

@SuppressWarnings("serial")
public class PanelVista extends JPanel{
	protected Sonido sonido;
	protected ControladorVistas controladorVistas;

    protected PanelVista (ControladorVistas controladorVistas){
    	this.controladorVistas = controladorVistas;
    }
    public void setSonido(String nombreArchivo) {
    	sonido= new Sonido(nombreArchivo);
    }
	public void reproducirSonidoPanel() {
		// TODO Auto-generated method stub
		if(sonido!=null) {
			sonido.reproducir();
		}
	}
    

}
