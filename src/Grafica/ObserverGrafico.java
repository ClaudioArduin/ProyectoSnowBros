package Grafica;

import Juego.ElementoLogico;

import java.awt.Image;
import javax.swing.*; 

public class ObserverGrafico extends JLabel {
	
	private static final long serialVersionUID = 1L;
	protected ElementoLogico elementoObservado;

	public ObserverGrafico(ElementoLogico elem) {
		super();
		elementoObservado = elem;
		actualizar();
	}

	  public void actualizar() {
        Image iconoOriginal = elementoObservado.getRopero().getRutaImagenActual();

        Image imagenEscalada = iconoOriginal.getScaledInstance(elementoObservado.getAncho(), elementoObservado.getAlto(), Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(imagenEscalada)); 

        int x = elementoObservado.getX();
        int y = elementoObservado.getY();
        setBounds(x, y, elementoObservado.getAncho(), elementoObservado.getAlto());
        
    }
	



}
