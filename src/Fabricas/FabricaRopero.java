package Fabricas;

import javax.swing.ImageIcon;

import java.awt.Image;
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
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Bro/bro_parado_izq.png");
		retornar.put(1, rutaCarpeta+"/Bro/bro_caminando_izq.png"); // pie derecho adelante
		retornar.put(2, rutaCarpeta+"/Bro/bro_caminando_2_izq.png"); // pie izquierdo adelante
		retornar.put(3, rutaCarpeta+"/Bro/bro_transicion_izq.png");
		retornar.put(4, rutaCarpeta+"/Bro/bro_parado_der.png");
		retornar.put(5, rutaCarpeta+"/Bro/bro_caminando_der.png");
		retornar.put(6, rutaCarpeta+"/Bro/bro_caminando_2_der.png");
		retornar.put(7, rutaCarpeta+"/Bro/bro_transicion_der.png");
		retornar.put(8, rutaCarpeta+"/Bro/bro_saltando_izq.png");
		retornar.put(9, rutaCarpeta+"/Bro/bro_saltando_der.png");
		retornar.put(10, rutaCarpeta+"/Bro/bro_empuja_izq.png");
		retornar.put(11, rutaCarpeta+"/Bro/bro_empuja_der.png");
		retornar.put(12, rutaCarpeta+"/Bro/bro_disp_izq.png");
		retornar.put(13, rutaCarpeta+"/Bro/bro_disp_der.png"); 
		retornar.put(14, rutaCarpeta+"/Bro/bro_muriendo.png");
		retornar.put(15, rutaCarpeta+"/Bro/bro_subiendo_escalera_der.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoTrollRojo() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/TrollRojo/troll_rojo_parado.png");
		retornar.put(1, rutaCarpeta+"/TrollRojo/troll_rojo_caminando_izq.png");
		retornar.put(2, rutaCarpeta+"/TrollRojo/troll_rojo_caminando_der.png");
		retornar.put(3, rutaCarpeta+"/BolaNieve/bola_nieve_1.png");
		retornar.put(4, rutaCarpeta+"/TrollRojo/troll_rojo_congelado_1_der.png");
		retornar.put(5, rutaCarpeta+"/TrollRojo/troll_rojo_congelado_1_izq.png");
		retornar.put(6, rutaCarpeta+"/TrollRojo/troll_rojo_cayendo_der.png");
		retornar.put(7, rutaCarpeta+"/TrollRojo/troll_rojo_cayendo_izq.png");
		//retornar.put(8, rutaCarpeta+"/TrollRojo/troll_rojo_transicion_izquierda.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoTrollAmarillo() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(1, rutaCarpeta+"/TrollAmarillo/troll_amarillo_corriendo_der.png");
		retornar.put(2, rutaCarpeta+"/TrollAmarillo/troll_amarillo_corriendo_izq.png");
		retornar.put(6, rutaCarpeta+"/TrollAmarillo/troll_amarillo_saltando_der.png");
		retornar.put(7, rutaCarpeta+"/TrollAmarillo/troll_amarillo_saltando_izq.png");
		retornar.put(4, rutaCarpeta+"/TrollAmarillo/troll_amarillo_congelado_1_der.png");
		retornar.put(5, rutaCarpeta+"/TrollAmarillo/troll_amarillo_congelado_1_izq.png");
		retornar.put(3, rutaCarpeta+"/BolaNieve/bola_nieve_1.png");
		
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoRanaDeFuego() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/RanaDeFuego/rana_fuego_parada_der.png");
		retornar.put(3, rutaCarpeta+"/BolaNieve/bola_nieve_1.png");
		retornar.put(2, rutaCarpeta+"/RanaDeFuego/rana_fuego_camina_izq.png");
		retornar.put(1, rutaCarpeta+"/RanaDeFuego/rana_fuego_camina_der.png");
		retornar.put(6, rutaCarpeta+"/RanaDeFuego/rana_fuego_cayendo_der.png");
		retornar.put(7, rutaCarpeta+"/RanaDeFuego/rana_fuego_cayendo_izq.png");
		retornar.put(8, rutaCarpeta+"/RanaDeFuego/rana_fuego_disparando_der.png");
		retornar.put(9, rutaCarpeta+"/RanaDeFuego/rana_fuego_disparando_izq.png");
		retornar.put(4, rutaCarpeta+"/RanaDeFuego/rana_fuego_congelado_1_der.png");
		retornar.put(5, rutaCarpeta+"/RanaDeFuego/rana_fuego_congelado_1_izq.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoCalabaza() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Calabaza/calabaza_parada_der.png");
		retornar.put(1, rutaCarpeta+"/Calabaza/calabaza_parada_der.png");
		retornar.put(2, rutaCarpeta+"/Calabaza/calabaza_parada_izq.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoFantasma() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(1, rutaCarpeta+"/Calabaza/fantasma_der.png");//derecha
		retornar.put(2, rutaCarpeta+"/Calabaza/fantasma_izq.png");//izquierda
	
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoParedDestructible() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 200, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoPared() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();

		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(20, 700, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	public Ropero crearRoperoParedPlataforma() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();

		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(1, 1, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoSensor() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();

		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(1, 1, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}


	public Ropero crearRoperoSueloResbaladizo() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(240, 40, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoTrampa() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/pared.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 15, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoEscaleraLarga() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/escaleraLarga.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(50, 250, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoEscaleraCorta() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/escaleraCorta.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(50, 130, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoPlataformaQuebradiza() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(240, 40, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoPlataformaEstatica() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(240, 40, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}

	public Ropero crearRoperoPlataformaMovil() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<Integer, String>();
		retornar.put(0, rutaCarpeta+"/Estructuras/estatica.png");
		
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(100, 40, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoDisparoBomba() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/Jefes/disparo_bomba.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(20, 100, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoDisparoFuego() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/BolaFuego/bola_fuego_der.png");
		retornar.put(3, rutaCarpeta+"/BolaFuego/bola_fuego_der_1.png");
		retornar.put(2, rutaCarpeta+"/BolaFuego/bola_fuego_der_2.png");
		retornar.put(1, rutaCarpeta+"/BolaFuego/bola_fuego_izq.png");
		retornar.put(4, rutaCarpeta+"/BolaFuego/bola_fuego_izq_1.png");
		retornar.put(5, rutaCarpeta+"/BolaFuego/bola_fuego_izq_2.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(100, 50, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoBolaDeNieve() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/BolaNieve/bola_nieve_1.png");
		retornar.put(1, rutaCarpeta+"/BolaNieve/bola_nieve_2.png");
		retornar.put(2, rutaCarpeta+"/BolaNieve/bola_nieve_3.png");
		retornar.put(3, rutaCarpeta+"/BolaNieve/bola_nieve_4.png");
		retornar.put(4, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_1.png");
		retornar.put(5, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_2.png");
		retornar.put(6, rutaCarpeta+"/BolaNieve/bola_nieve_derritiendose_3.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(20, 100, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoDisparoNieve() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/Bro/disparo_nieve_der.png");
		retornar.put(1, rutaCarpeta+"/Bro/disparo_nieve_izq.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoAzul() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_azul.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	public Ropero crearRoperoRojo() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_roja.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	public Ropero crearRoperoVidaExtra() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/VidaExtra.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	public Ropero crearRoperoVerde() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/pocion_verde.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	public Ropero crearRoperoFruta() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/PowerUps/fruta.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoMoghera() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/Jefes/Moghera.png");
		//llenar el mapeo
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);
	}
	
	public Ropero crearRoperoKamakichi() {
		Map<Integer, Image> cache = new HashMap<Integer, Image>();
		Map<Integer, String> retornar = new HashMap<>();
		retornar.put(0, rutaCarpeta+"/Jefes/Gamakichi.png");
		for(Map.Entry<Integer, String> entry : retornar.entrySet()) {
			Image imagen = new ImageIcon(getClass().getResource(entry.getValue())).getImage();
			Image im = imagen.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
			cache.put(entry.getKey(), im);
		}
		return new Ropero(cache, 0);

	}
	
}