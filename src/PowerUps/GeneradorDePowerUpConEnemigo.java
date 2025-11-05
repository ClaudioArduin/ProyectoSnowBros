package PowerUps;

import java.util.Random;

import Fabricas.FabricaElementosJuego;
import Juego.Juego;
import Juego.Nivel;
import Personajes.Enemigo;

public class GeneradorDePowerUpConEnemigo {
	protected Nivel miNivel;
	protected FabricaElementosJuego miFabrica;
	protected Juego juego;
	private Random random = new Random(); 
	
	public GeneradorDePowerUpConEnemigo(Juego j, Nivel nivel, FabricaElementosJuego fabrica, int x, int y) {
		miNivel = nivel;
		miFabrica = fabrica;
		juego = j;
		intentarGenerarPowerUp(x, y);
	}
	
    public void intentarGenerarPowerUp(int x, int y) {
        // Probabilidad de aparición global (por ejemplo 15%)
        double probabilidad = 0.15;
 
        if (random.nextDouble() < probabilidad) {
        	PowerUp powerUp = generarPowerUpRandom(x, y);
        	powerUp.setJuego(juego);
        	powerUp.setNivel(miNivel);
            miNivel.agregarPowerUp(powerUp);
        }
    }

    private PowerUp generarPowerUpRandom(int x, int y) {
        int tipo = random.nextInt(3); // tres tipos distintos por ahora
 
        switch (tipo) { 
            case 0: return miFabrica.crearPowerUpAzul(x, y, null); 
            		
            case 1: return miFabrica.crearPowerUpRojo(x, y, null);             
            case 2: return miFabrica.crearPowerUpFruta(x, y, null);
            default : return miFabrica.crearPowerUpRojo(x, y, null);
        } 
    }
}
