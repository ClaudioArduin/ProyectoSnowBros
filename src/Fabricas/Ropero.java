package Fabricas;

import java.awt.Image;
import java.util.Map;

public class Ropero {
	
	protected Map<Integer, Image> misSprites;
	protected int estadoActual;

    // El constructor recibe el mapa de la fábrica
    public Ropero(Map<Integer, Image> sprites, int estado) {
        this.misSprites = sprites;
        estadoActual = estado;
    }

    public void setEstadoActual(int e){
		estadoActual = e;
	}

	public Image getRutaImagenActual() {
		return misSprites.get(estadoActual);
	}

	public int getEstadoActual() {
		return estadoActual;
	}

}
