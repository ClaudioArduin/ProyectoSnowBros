
package Juego;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Scanner;

import Fabricas.FabricaElementosJuego;
import Obstaculos.Pared;
import Personajes.Bro;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;
import Plataforma.PlataformaEstatica;
import Plataforma.PlataformaMovil;
import Plataforma.PlataformaQuebradiza;
import PowerUps.*;

public class GeneradorDeNivel {

	
	public GeneradorDeNivel() {
	}
	public Nivel generarNivel1(FabricaElementosJuego fabricaDeElementos, Juego j) { 
	        Nivel nuevoNivel = new Nivel();
	        //leemos el archivo txt.
	        InputStream inputStream = getClass().getResourceAsStream("/Recursos/Niveles/Nivel_Uno.txt");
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
	                    trollRojo.setJuego(j);
	                    //nuevoNivel.agregarMovibleHilo(trollRojo);Para tener un Hilo
	                    break;
	                
	                case "TROLL_AMARILLO":
	                	TrollAmarillo trollAmarillo= fabricaDeElementos.crearTrollAmarillo(x, y);
	                    nuevoNivel.agregarEnemigo(trollAmarillo);
	                    //trollRojo.setJuego(j)
	                    break;
	                
	                case "RANA_DE_FUEGO":
	                    // Le dice a la fábrica que cree un enemigo y lo añade al nivel
	                	RanaDeFuego ranaDeFuego= fabricaDeElementos.crearRanaDeFuego(x, y);
	                    nuevoNivel.agregarEnemigo(ranaDeFuego);
	                    break;
	                    
	                case "MOVIL":
	                	PlataformaMovil movil= fabricaDeElementos.crearPlataformaMovil(x, y);
	                    nuevoNivel.agregarElemento(movil);
	                    //nuevoNivel.agregarPlataformaMovilHilo(movil); Para tener un Hilo
	                    break;
	                    
	                case "QUEBRADIZA":
	                	PlataformaQuebradiza quebradiza= fabricaDeElementos.crearPlataformaQuebradiza(x, y);
	                    nuevoNivel.agregarElemento(quebradiza);
	                    break;
	                    
	                case "ESTATICA":
	                	PlataformaEstatica estatica= fabricaDeElementos.crearPlataformaEstatica(x, y);
	                    nuevoNivel.agregarElemento(estatica);
	                    estatica.setNivel(nuevoNivel);
						break;
	                 
	                case "PARED": 
	                	Pared pared= fabricaDeElementos.crearPared(x, y);
	                	nuevoNivel.agregarElemento(pared);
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
	                	Azul azul = fabricaDeElementos.crearPowerUpAzul(x, y);
	                	nuevoNivel.agregarElemento(azul);
	                	azul.setNivel(nuevoNivel);
	                	azul.setJuego(j);
	                	break;
	                case "ROJO" : 
	                	Rojo rojo = fabricaDeElementos.crearPowerUpRojo(x, y);
	                	nuevoNivel.agregarElemento(rojo);
	                	rojo.setNivel(nuevoNivel);
	                	rojo.setJuego(j);
	                case "VIDA_EXTRA":
	                	VidaExtra vidaExtra= fabricaDeElementos.crearPowerUpVidaExtra(x,y);
	                	nuevoNivel.agregarElemento(vidaExtra);
	                	vidaExtra.setNivel(nuevoNivel);
	                	vidaExtra.setJuego(j);
	                	break;
	                case "FRUTA":
	                	Fruta fruta= fabricaDeElementos.crearPowerUpFruta(x,y);
	                	nuevoNivel.agregarElemento(fruta);
	                	fruta.setNivel(nuevoNivel);
	                	fruta.setJuego(j);
	                	break;
	               }//switch 
	            }//while
            
	        return nuevoNivel;
	    }//metodo

	public void generarNivel2(){
		
	}
	
}
