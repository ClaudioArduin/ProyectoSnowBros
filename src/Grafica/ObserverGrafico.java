package Grafica;

import Grafica.Observer;
import Juego.ElementoLogico;

import java.awt.Image;
import java.util.*; 
import javax.swing.*; 

public class ObserverGrafico extends JLabel implements Observer {
	
	private static final long serialVersionUID = 1L;
	protected ElementoLogico elementoObservado;

	public ObserverGrafico(ElementoLogico elem) {
		super();
		elementoObservado = elem;
		actualizar();
	}
	
	@Override
	  public void actualizar() {
        String rutaImagen = elementoObservado.getRopero().getRutaImagenActual();
        ImageIcon iconoOriginal = new ImageIcon(getClass().getResource(rutaImagen));

        // Escalar según ancho y alto de la entidad
        Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(elementoObservado.getAncho(), elementoObservado.getAlto(), Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(imagenEscalada)); 

        // Posicionar el JLabel según coordenadas de la entidad
        int x = elementoObservado.getX();
        int y = elementoObservado.getY();
        setBounds(x, y, elementoObservado.getAncho(), elementoObservado.getAlto());
    }
	



}
