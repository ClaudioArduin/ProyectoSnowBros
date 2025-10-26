package Fabricas;

import java.util.HashMap;
import java.util.Map;
public class FabricaRopero {
	protected String rutaCarpeta;
	protected int i=0;
	
	public FabricaRopero(String ruta) {
		
	     rutaCarpeta = ruta;
	}
	//en cada uno de estos metodos lo que se debera hacer es generar un
	// mapeo<estado(int) ; rutaDeLaImagen(String)> donde la imagen se saca de rutaCarpeta
	//luego los roperos reciven ese mapeo y el estado actual en el que se encuentran (inicia en 0).
	public Ropero crearRoperoBro() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Bro/bro_parado.png");
		retornar.put(1, rutaCarpeta+"/Bro/bro_caminando_izq.png"); // pie derecho adelante
		retornar.put(2, rutaCarpeta+"/Bros/bro_caminando_2_izq.png"); // pie izquierdo adelante
		retornar.put(3, rutaCarpeta+"/Bro/bro_transicion_izq.png");
		i++;
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollRojo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/TrollRojo/troll_rojo_parado.png");
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollAmarillo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/TrollAmarillo/troll_amarillo_parado.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoRanaDeFuego() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoCalabaza() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Calabaza/calabaza_parada.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoFantasma() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Fantasma/fantasma_.png");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoParedDestructible() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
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

	public Ropero crearRoperoPlataformaQuebradiza() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		//aca llenamos el mapeo.
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoPlataformaEstatica() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		 
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoPlataformaMovil() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.jpg");
		
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoDisparoBomba() {
		Map<Integer, String> retornar = new HashMap<>();
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoDisparoFuego() {
		Map<Integer, String> retornar = new HashMap<>();
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoDisparoNieve() {
		Map<Integer, String> retornar = new HashMap<>();
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	
	public Ropero crearRoperoAzul() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_azul.png");
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoRojo() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_roja.png");
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoVidaExtra() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/VidaExtra.png");
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoFruta() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/fruta.png");
		return new Ropero(retornar, 0);
	}
}