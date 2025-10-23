package Fabricas;

import java.util.HashMap;
import java.util.Map;
public class FabricaRopero {
	protected String rutaCarpeta;
	
	public FabricaRopero(String ruta) {
		
	     rutaCarpeta = ruta;
	}
	//en cada uno de estos metodos lo que se debera hacer es generar un
	// mapeo<estado(int) ; rutaDeLaImagen(String)> donde la imagen se saca de rutaCarpeta
	//luego los roperos reciven ese mapeo y el estado actual en el que se encuentran (inicia en 0).
	public Ropero crearRoperoBro() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/bro_parado.jpg");
		retornar.put(1, rutaCarpeta+"/bro_caminando.jpg"); // pie derecho adelante
		retornar.put(2, rutaCarpeta+"/bro_caminando_2.jpg"); // pie izquierdo adelante
		retornar.put(3, rutaCarpeta+"/bro_transicion.jpg");
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollRojo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/troll_rojo_parado.jpg");
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollAmarillo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/troll_amarillo_parado.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoRanaDeFuego() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/rana_fuego_parada.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoCalabaza() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/calabaza_parada.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoFantasma() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoParedDestructible() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoPared() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoSueloResbaladizo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrampa() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoEscalera() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoQuebradiza() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoEstatica() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		 
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoMovil() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}
}