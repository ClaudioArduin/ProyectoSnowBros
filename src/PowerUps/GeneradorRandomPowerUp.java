package PowerUps;

import java.util.Random;

import Fabricas.FabricaElementosJuego;
import Juego.Juego;
import Juego.Nivel;

public class GeneradorRandomPowerUp {
	protected Nivel miNivel;
	protected FabricaElementosJuego miFabrica;
	protected Juego juego;
	private Random random = new Random();
	
	public GeneradorRandomPowerUp(Juego j, Nivel nivel, FabricaElementosJuego fabrica) {
		miNivel = nivel;
		miFabrica = fabrica;
		juego= j;
	}
	
    public void intentarGenerarPowerUp() {
        float probabilidad = 0.1f;
 
        if (random.nextDouble() < probabilidad) {
        	int x = random.nextInt(800); 
            int y = random.nextInt(600);
        	PowerUp powerUp = generarPowerUpRandom(x, y);
        	powerUp.setJuego(juego);
        	powerUp.setNivel(miNivel);
            miNivel.agregarPowerUp(powerUp);
            juego.registrarElemento(powerUp);
        }
    }
    
    public void intentarGenerarPowerUpConEnemigo(int x, int y) {
    	float probabilidad = 0.3f;
        if (random.nextFloat() < probabilidad) {
        	PowerUp powerUp = generarPowerUpRandomEnemigo(x, y);
        	powerUp.setJuego(juego);
        	powerUp.setNivel(miNivel);
            miNivel.agregarPowerUp(powerUp);
            juego.registrarElemento(powerUp);
        }
    }

    private PowerUp generarPowerUpRandom(int x, int y) {
        int tipo = random.nextInt(1);
        switch (tipo) {  
            case 0: return miFabrica.crearPowerUpVidaExtra(x, y, null);
            case 1: return miFabrica.crearPowerUpVerde(x, y, null);   
            default : return miFabrica.crearPowerUpVidaExtra(x, y, null);
        } 
    }
    
    private PowerUp generarPowerUpRandomEnemigo(int x, int y) {
    	int tipo = random.nextInt(3);
        switch (tipo) { 
            case 0: return miFabrica.crearPowerUpAzul(x, y, null); 
            case 1: return miFabrica.crearPowerUpRojo(x, y, null);             
            case 2: return miFabrica.crearPowerUpFruta(x, y, null);
            case 3: return miFabrica.crearPowerUpVerde(x, y, null);
            default : return miFabrica.crearPowerUpRojo(x, y, null);
        }  
    }
}
