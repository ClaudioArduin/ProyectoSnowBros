package Juego;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Scanner;

import Fabricas.FabricaElementosJuego;
import Personajes.Bro;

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
	                    nuevoNivel.agregarEnemigo(fabricaDeElementos.crearTrollRojo(x, y));
	                    break;
	                
	                case "TROLL_AMARILLO":
	                    nuevoNivel.agregarEnemigo(fabricaDeElementos.crearTrollAmarillo(x, y));
	                    break;
	                
	                case "RANA_DE_FUEGO":
	                    // Le dice a la fábrica que cree un enemigo y lo añade al nivel
	                    nuevoNivel.agregarEnemigo(fabricaDeElementos.crearRanaDeFuego(x, y));
	                    break;
	                    
	                case "CALABAZA":
	                    nuevoNivel.agregarEnemigo(fabricaDeElementos.crearCalabaza(x, y));
	                    break;
	                    
	                case "FANTASMA":
	                    nuevoNivel.agregarEnemigo(fabricaDeElementos.crearFantasma(x, y));
	                    break;
	                    
	                case "MOVIL":
	                    nuevoNivel.agregarElemento(fabricaDeElementos.crearMovil(x, y));
	                    break;
	                    
	                case "QUEBRADIZA":
	                    nuevoNivel.agregarElemento(fabricaDeElementos.crearQuebradiza(x, y));
	                    break;
	                    
	                case "ESTATICA":
	                    nuevoNivel.agregarElemento(fabricaDeElementos.crearEstatica(x, y));
	                    break;
	                 
	                case "PARED": 
	                	nuevoNivel.agregarElemento(fabricaDeElementos.crearPared(x, y));
	            
	                case "BRO":
	                    // Crea a Bro y le dice al nivel dónde empieza
	                	
	                    Bro bro = fabricaDeElementos.crearBro(x, y);
	                    nuevoNivel.agregarBro(bro);
	                    nuevoNivel.agergarBroHilo(bro);
	                    break;
	                
	               }
	            } 
            
	        return nuevoNivel;
	    }

	public void generarNivel2(){
		
	}
}
