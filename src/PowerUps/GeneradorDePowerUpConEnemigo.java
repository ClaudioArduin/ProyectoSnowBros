package PowerUps;

import java.util.Random;

import Fabricas.FabricaElementosJuego;
import Juego.Juego;
import Juego.Nivel;

public class GeneradorDePowerUpConEnemigo {
	protected Nivel miNivel;
	protected FabricaElementosJuego miFabrica;
	protected Juego juego;
	private Random random = new Random(); 
	
	public GeneradorDePowerUpConEnemigo(Juego j, Nivel nivel, FabricaElementosJuego fabrica) {
		miNivel = nivel;
		miFabrica = fabrica;
		juego = j;
	}
	
    public void intentarGenerarPowerUp(int x, int y) {
<<<<<<< HEAD
        float probabilidad = 0.15f;
=======
        float probabilidad = 1f;
 
>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
        if (random.nextFloat() < probabilidad) {
        	System.out.print("holis");
        	PowerUp powerUp = generarPowerUpRandom(x, y);
        	powerUp.setJuego(juego);
        	powerUp.setNivel(miNivel);
            miNivel.agregarPowerUp(powerUp);
        }
    }

    private PowerUp generarPowerUpRandom(int x, int y) {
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
