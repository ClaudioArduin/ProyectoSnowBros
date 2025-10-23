package Fabricas;

import java.util.Map;

public class Ropero {
	
	protected Map<Integer, String> misSprites;
	protected int estadoActual;

    // El constructor recibe el mapa de la fábrica
    public Ropero(Map<Integer, String> sprites, int estado) {
        this.misSprites = sprites;
        estadoActual = estado;
    }

    public void setEstadoActual(int e){
		estadoActual = e;
	}

	public String getRutaImagenActual() {
		return misSprites.get(estadoActual);
	}

}
