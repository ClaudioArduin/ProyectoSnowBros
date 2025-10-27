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
		retornar.put(0, rutaCarpeta+"/Bro/bro_parado_izq.png");
		retornar.put(1, rutaCarpeta+"/Bro/bro_caminando_izq.png"); // pie derecho adelante
		retornar.put(2, rutaCarpeta+"/Bros/bro_caminando_2_izq.png"); // pie izquierdo adelante
		retornar.put(3, rutaCarpeta+"/Bro/bro_transicion_izq.png");
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollRojo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/TrollRojo/troll_rojo_parado.png");
		retornar.put(1, rutaCarpeta+"/TrollRojo/troll_rojo_caminando_izquierda.png");
		//retornar.put(2, rutaCarpeta+"/TrollRojo/troll_rojo_aterrizando.png");
		//retornar.put(0, rutaCarpeta+"/TrollRojo/troll_rojo_saltando.png");
		//retornar.put(0, rutaCarpeta+"/TrollRojo/troll_rojo_transicion_izquierda.png");
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoTrollAmarillo() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/TrollAmarillo/troll_amarillo_parado.jpg");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoRanaDeFuego() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada_der.png");
		retornar.put(1, rutaCarpeta+"/RanaDeFuego/rana_caminando_izq.png");
		retornar.put(2, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada.png");
		retornar.put(3, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada.png");
		retornar.put(4, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada.png");
		
		return new Ropero(retornar, 0);
	}

	public Ropero crearRoperoCalabaza() {
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Calabaza/calabaza_parada_der.png");
		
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
		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		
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
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoDisparoBomba() {
		Map<Integer, String> retornar = new HashMap<>();
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoDisparoFuego() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/BolaFuego/bola_fuego.png");
		return new Ropero(retornar, 0);
	}
	
	public Ropero crearRoperoDisparoNieve() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/BolaNieve/bola_nieve_1.png");
		retornar.put(1, rutaCarpeta+"/BolaNieve/bola_nieve_2.png");
		retornar.put(2, rutaCarpeta+"/BolaNieve/bola_nieve_3.png");
		retornar.put(3, rutaCarpeta+"/BolaNieve/bola_nieve_4.png");
		retornar.put(4, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_1.png");
		retornar.put(5, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_2.png");
		retornar.put(6, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_3.png");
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
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoVerde() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_verde.png");
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	public Ropero crearRoperoFruta() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/fruta.png");
		return new Ropero(retornar, 0);
	}
	
	public Ropero crearRoperoMoghera() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/VidaExtra.png");
		//llenar el mapeo
		return new Ropero(retornar, 0);
	}
	
	public Ropero crearRoperoKamakichi() {
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/VidaExtra.png");
		return new Ropero(retornar, 0);

	}
	
}