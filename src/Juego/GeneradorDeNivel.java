
package Juego;

import java.io.InputStream;
import java.util.Scanner;

import Fabricas.FabricaElementosJuego;

public class GeneradorDeNivel {
	public GeneradorDeNivel() {
	}
	public void generarNivel1(FabricaElementosJuego fabricaDeElementos, Nivel nuevoNivel) { 
	        nuevoNivel.setNumeroDeNivel(1);
	        leerArchivoTXT("/Recursos/Niveles/Nivel_Uno.txt", fabricaDeElementos);
	    }

	public void generarNivel2(FabricaElementosJuego fabricaDeElementos, Nivel nuevoNivel){
        nuevoNivel.setNumeroDeNivel(2); 
        leerArchivoTXT("/Recursos/Niveles/Nivel_Dos.txt", fabricaDeElementos);	
	} 
	
	public void leerArchivoTXT(String ruta, FabricaElementosJuego fabricaDeElementos) {
		InputStream inputStream = getClass().getResourceAsStream(ruta);
        if (inputStream == null) {
            System.err.println("❌ No se encontró el archivo del nivel");
            return;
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
                	fabricaDeElementos.crearTrollRojo(x, y);
                    //nuevoNivel.agregarMovibleHilo(trollRojo);Para tener un Hilo
                    break;
                
                case "TROLL_AMARILLO":
                	fabricaDeElementos.crearTrollAmarillo(x, y);
                    break;
                case "FANTASMA":
                	fabricaDeElementos.crearFantasma(x, y);
                    break;
				case "CALABAZA":
                	fabricaDeElementos.crearCalabaza(x, y);
                    break;
                
                case "RANA_DE_FUEGO":
                    // Le dice a la fábrica que cree un enemigo y lo añade al nivel
                	fabricaDeElementos.crearRanaDeFuego(x, y);
                    break;
                    
                case "MOVIL":
                	fabricaDeElementos.crearPlataformaMovil(x, y);
                    //nuevoNivel.agregarPlataformaMovilHilo(movil); Para tener un Hilo
                    break;
                    
                case "QUEBRADIZA":
                	fabricaDeElementos.crearPlataformaQuebradiza(x, y);
                    break;
                    
                case "ESTATICA":
                	fabricaDeElementos.crearPlataformaEstatica(x, y);
					break;
				
                case "ESCALERA": 
                	fabricaDeElementos.crearEscalera(x, y);
                	break;
                 
                case "PARED": 
                	fabricaDeElementos.crearPared(x, y);
                	break;

                case "PARED_PLATAFORMA": 
                	fabricaDeElementos.crearParedDePlataforma(x, y);
                	break;
                	
                case "PARED_DESTRUCTIBLE": 
                	fabricaDeElementos.crearParedDestructible(x, y);;
                	break;

                case "SENSOR_BORDE_PLATAFORMA": 
                	fabricaDeElementos.crearSensorBordePlataforma(x, y);
                	break;

                case "SENSOR_FIN_MAPA": 
                	fabricaDeElementos.crearSensorFinDeMapa(x, y);
                	break;
            
                case "TRAMPA": 
                	fabricaDeElementos.crearTrampa(x, y);
                	break;	
                	
                case "SUELO_RESBALADIZO": 
                	fabricaDeElementos.crearSueloResbaladizo(x, y);
                	break;
            
                case "BRO":
                    // Crea a Bro y le dice al nivel dónde empieza
                    fabricaDeElementos.crearBro(x, y);
                    //nuevoNivel.agergarBroHilo(bro);Para tener un Hilo
                    break;
                    
                case "AZUL" : 
                	fabricaDeElementos.crearPowerUpAzul(x, y, nombre);
                	break;
                	
                case "ROJO" : 
                	fabricaDeElementos.crearPowerUpRojo(x, y,nombre);
                	break;
                	
                case "VERDE":
                	fabricaDeElementos.crearPowerUpVerde(x,y,nombre);
                	break;
                	
                case "FRUTA":
                	fabricaDeElementos.crearPowerUpFruta(x,y,nombre);
                	break;
                	
                case "VIDA_EXTRA":
                	fabricaDeElementos.crearPowerUpVidaExtra(x,y, nombre);
                	break;
                	
               }//switch 
            }//while
            sc.close();
	}
	
}
