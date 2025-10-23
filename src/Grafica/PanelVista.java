package Grafica;

import javax.swing.JPanel;

@SuppressWarnings("serial")
public class PanelVista extends JPanel{
	protected ControladorVistas controladorVistas;

    protected PanelVista (ControladorVistas controladorVistas){
    	this.controladorVistas = controladorVistas;
    }
    

}
