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
import Plataforma.Estatica;
import Plataforma.Movil;
import Plataforma.Quebradiza;

public class GeneradorDeNivel {
	
	
	public GeneradorDeNivel() {
	}
	
	public Nivel generarNivel1(FabricaElementosJuego fabricaDeElementos) { 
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
	                    nuevoNivel.agregarMovibleHilo(trollRojo);
	                    break;
	                
	                case "TROLL_AMARILLO":
	                	TrollAmarillo trollAmarillo= fabricaDeElementos.crearTrollAmarillo(x, y);
	                    nuevoNivel.agregarEnemigo(trollAmarillo);
	                    break;
	                
	                case "RANA_DE_FUEGO":
	                    // Le dice a la fábrica que cree un enemigo y lo añade al nivel
	                	RanaDeFuego ranaDeFuego= fabricaDeElementos.crearRanaDeFuego(x, y);
	                    nuevoNivel.agregarEnemigo(ranaDeFuego);
	                    break;
	                    
	                case "MOVIL":
	                	Movil movil= fabricaDeElementos.crearMovil(x, y);
	                    nuevoNivel.agregarElemento(movil);
	                    nuevoNivel.agregarPlataformaMovilHilo(movil);
	                    break;
	                    
	                case "QUEBRADIZA":
	                	Quebradiza quebradiza= fabricaDeElementos.crearQuebradiza(x, y);
	                    nuevoNivel.agregarElemento(quebradiza);
	                    break;
	                    
	                case "ESTATICA":
	                	Estatica estatica= fabricaDeElementos.crearEstatica(x, y);
	                    nuevoNivel.agregarElemento(estatica);
	                    break;
	                 
	                case "PARED": 
	                	Pared pared= fabricaDeElementos.crearPared(x, y);
	                	nuevoNivel.agregarElemento(pared);
	                	break;
	            
	                case "BRO":
	                    // Crea a Bro y le dice al nivel dónde empieza
	                	
	                    Bro bro = fabricaDeElementos.crearBro(x, y);
	                    nuevoNivel.agregarBro(bro);
	                    nuevoNivel.agregarBroHilo(bro);
	                    break;
	                
	               }//switch
	            }//while
            
	        return nuevoNivel;
	    }//metodo

	public void generarNivel2(){
		
	}
	
}
