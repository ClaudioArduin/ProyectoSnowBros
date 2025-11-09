
package Juego;

import java.io.InputStream;
import java.util.Scanner;

import Fabricas.FabricaElementosJuego;
import Obstaculos.*;
import Personajes.*;
import Plataforma.*;
import PowerUps.*;

public class GeneradorDeNivel {
	public GeneradorDeNivel() {
	}
	public Nivel generarNivel1(FabricaElementosJuego fabricaDeElementos, Juego j) { 
	        Nivel nuevoNivel = new Nivel(j);
	        nuevoNivel.setNumeroDeNivel(1);
	        return leerArchivoTXT("/Recursos/Niveles/Nivel_Uno.txt", fabricaDeElementos, j, nuevoNivel);
	    }

	public Nivel generarNivel2(FabricaElementosJuego fabricaDeElementos, Juego j){
		Nivel nuevoNivel = new Nivel(j);
        nuevoNivel.setNumeroDeNivel(2);
        return leerArchivoTXT("/Recursos/Niveles/Nivel_Dos.txt", fabricaDeElementos, j, nuevoNivel);	
	} 
	
	public Nivel leerArchivoTXT(String ruta, FabricaElementosJuego fabricaDeElementos, Juego j, Nivel nuevoNivel) {
		InputStream inputStream = getClass().getResourceAsStream(ruta);
        if (inputStream == null) {
            System.err.println("❌ No se encontró el archivo del nivel");
            return null; 
        }
        Scanner sc = new Scanner(inputStream);

            while (sc.hasNextLine()) {
                String linea = sc.nextLine().trim();
                if (linea.isEmpty()) continue; // salta líneas vacías

                // Divide la línea en partes
                String[] partes = linea.split("\\s+"); // separa por espacios

                String nombre = partes[0];
                int x = Integer.parseInt(partes[1]);
                int y = Integer.parseInt(partes[2]);                
                
                switch (nombre) { 
                case "TROLL_ROJO":
                    // Le dice a la fábrica que cree un Troll Rojo y la añade al nivel
                	TrollRojo trollRojo=fabricaDeElementos.crearTrollRojo(x, y);
                    nuevoNivel.agregarEnemigo(trollRojo);
                    nuevoNivel.agregarElemento(trollRojo);
                    nuevoNivel.agregarMovible(trollRojo);
                    trollRojo.setNivel(nuevoNivel);
                    trollRojo.setJuego(j);
                    //nuevoNivel.agregarMovibleHilo(trollRojo);Para tener un Hilo
                    break;
                
                case "TROLL_AMARILLO":
                	TrollAmarillo trollAmarillo= fabricaDeElementos.crearTrollAmarillo(x, y);
                    nuevoNivel.agregarEnemigo(trollAmarillo);
                    nuevoNivel.agregarElemento(trollAmarillo);
                    nuevoNivel.agregarMovible(trollAmarillo);
                    trollAmarillo.setNivel(nuevoNivel);
                    trollAmarillo.setJuego(j);
                    break;
                case "FANTASMA":
                	Fantasma fantasma= fabricaDeElementos.crearFantasma(x, y);
                    nuevoNivel.agregarEnemigo(fantasma);
                    nuevoNivel.agregarElemento(fantasma);
                    nuevoNivel.agregarMovible(fantasma);
                    fantasma.setNivel(nuevoNivel);
                    fantasma.setJuego(j);
                    break;
				case "CALABAZA":
                	Calabaza calabaza= fabricaDeElementos.crearCalabaza(x, y);
                    nuevoNivel.agregarEnemigo(calabaza);
                    nuevoNivel.agregarElemento(calabaza);
                    nuevoNivel.agregarMovible(calabaza);
                    calabaza.setNivel(nuevoNivel);
                    calabaza.setJuego(j);
                    break;
                
                case "RANA_DE_FUEGO":
                    // Le dice a la fábrica que cree un enemigo y lo añade al nivel
                	RanaDeFuego ranaDeFuego= fabricaDeElementos.crearRanaDeFuego(x, y);
                    nuevoNivel.agregarEnemigo(ranaDeFuego);
                    nuevoNivel.agregarElemento(ranaDeFuego);
                    nuevoNivel.agregarMovible(ranaDeFuego);
                    ranaDeFuego.setNivel(nuevoNivel);
                    ranaDeFuego.setJuego(j);
                    break;
                    
                case "MOVIL":
                	PlataformaMovil movil= fabricaDeElementos.crearPlataformaMovil(x, y);
                    nuevoNivel.agregarElemento(movil);
                    nuevoNivel.agregarMovible(movil);
                    movil.setNivel(nuevoNivel);
                    movil.setJuego(j);
                    //nuevoNivel.agregarPlataformaMovilHilo(movil); Para tener un Hilo
                    break;
                    
                case "QUEBRADIZA":
                	PlataformaQuebradiza quebradiza= fabricaDeElementos.crearPlataformaQuebradiza(x, y);
                    nuevoNivel.agregarElemento(quebradiza);
                    quebradiza.setNivel(nuevoNivel);
                    quebradiza.setJuego(j);
                    break;
                    
                case "ESTATICA":
                	PlataformaEstatica estatica= fabricaDeElementos.crearPlataformaEstatica(x, y);
                    nuevoNivel.agregarElemento(estatica);
                    estatica.setNivel(nuevoNivel);
                    estatica.setJuego(j);
					break;
					
                case "ESCALERA_LARGA": 
                	Escalera escaleraL = fabricaDeElementos.crearEscaleraLarga(x, y);
                	nuevoNivel.agregarElemento(escaleraL);
                	escaleraL.setNivel(nuevoNivel);
                	escaleraL.setJuego(j);
                	break;
                case "ESCALERA_CORTA": 
                	Escalera escaleraC = fabricaDeElementos.crearEscaleraCorta(x, y);
                	nuevoNivel.agregarElemento(escaleraC);
                	escaleraC.setNivel(nuevoNivel);
                	escaleraC.setJuego(j);
                	break;
                 
                case "PARED": 
                	Pared pared= fabricaDeElementos.crearPared(x, y);
                	nuevoNivel.agregarElemento(pared);
                	pared.setNivel(nuevoNivel);
                	pared.setJuego(j);
                	break;

                case "PARED_PLATAFORMA": 
                	Pared paredPlataforna= fabricaDeElementos.crearParedDePlataforma(x, y);
                	nuevoNivel.agregarElemento(paredPlataforna);
                	paredPlataforna.setNivel(nuevoNivel);
                	paredPlataforna.setJuego(j);
                	break;
                	
                case "PARED_DESTRUCTIBLE": 
                	ParedDestructible paredDestructible = fabricaDeElementos.crearParedDestructible(x, y);
                	nuevoNivel.agregarElemento(paredDestructible);
                	paredDestructible.setNivel(nuevoNivel);
                	paredDestructible.setJuego(j);
                	break;

                case "SENSOR_BORDEPLATAFORMA": 
                	SensorBordePlataforma sensorBordePlataforma = fabricaDeElementos.crearSensorBordePlataforma(x, y);
                	nuevoNivel.agregarElemento(sensorBordePlataforma);
                	sensorBordePlataforma.setNivel(nuevoNivel);
                	sensorBordePlataforma.setJuego(j);
                	break;

                case "SENSOR_FIN_MAPA": 
                	SensorFinDeMapa sensorFinDeMapa = fabricaDeElementos.crearSensorFinDeMapa(x, y);
                	nuevoNivel.agregarElemento(sensorFinDeMapa);
                	sensorFinDeMapa.setNivel(nuevoNivel);
                	sensorFinDeMapa.setJuego(j);
                	break;
            
                	
                case "TRAMPA": 
                	Trampa trampa = fabricaDeElementos.crearTrampa(x, y);
                	nuevoNivel.agregarElemento(trampa);
                	trampa.setNivel(nuevoNivel);
                	trampa.setJuego(j);
                	break;	
                	
                	
                case "SUELO_RESBALADIZO": 
                	SueloResbaladizo sueloResbaladizo = fabricaDeElementos.crearSueloResbaladizo(x, y);
                	nuevoNivel.agregarElemento(sueloResbaladizo);
                	sueloResbaladizo.setNivel(nuevoNivel);
                	sueloResbaladizo.setJuego(j);
                	break;
              	
            
                case "BRO":
                    // Crea a Bro y le dice al nivel dónde empieza
                    Bro bro = fabricaDeElementos.crearBro(x, y);
                    nuevoNivel.agregarBro(bro);
                    bro.setNivel(nuevoNivel);
                    bro.setJuego(j);
                    //nuevoNivel.agergarBroHilo(bro);Para tener un Hilo
                    break;
                    
                case "AZUL" : 
                	Azul azul = fabricaDeElementos.crearPowerUpAzul(x, y, nombre);
                	nuevoNivel.agregarPowerUp(azul);
                	nuevoNivel.agregarElemento(azul);
                	azul.setNivel(nuevoNivel);
                	azul.setJuego(j);
                	break;
                	
                case "ROJO" : 
                	Rojo rojo = fabricaDeElementos.crearPowerUpRojo(x, y,nombre);
                	nuevoNivel.agregarPowerUp(rojo);
                	nuevoNivel.agregarElemento(rojo);
                	rojo.setNivel(nuevoNivel);
                	rojo.setJuego(j);
                	break;
                case "VERDE":
                	Verde verde= fabricaDeElementos.crearPowerUpVerde(x,y,nombre);
                	nuevoNivel.agregarPowerUp(verde);
                	nuevoNivel.agregarElemento(verde);
                	verde.setNivel(nuevoNivel);
                	verde.setJuego(j);
                	break;
                case "FRUTA":
                	Fruta fruta= fabricaDeElementos.crearPowerUpFruta(x,y,nombre);
                	nuevoNivel.agregarPowerUp(fruta);
                	nuevoNivel.agregarElemento(fruta);
                	fruta.setNivel(nuevoNivel);
                	fruta.setJuego(j);
                	break;
                case "VIDA_EXTRA":
                	VidaExtra vidaExtra= fabricaDeElementos.crearPowerUpVidaExtra(x,y, nombre);
                	nuevoNivel.agregarPowerUp(vidaExtra);
                	nuevoNivel.agregarElemento(vidaExtra);
                	vidaExtra.setNivel(nuevoNivel);
                	vidaExtra.setJuego(j);
                	break;
                	
               }//switch 
            }//while
            return nuevoNivel;
	}
	
}
