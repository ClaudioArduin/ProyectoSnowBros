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
		intentarGenerarPowerUp();
	}
	
    public void intentarGenerarPowerUp() {
        float probabilidad = 0.05f;
 
        if (random.nextDouble() < probabilidad) {
        	int x = random.nextInt(800); 
            int y = random.nextInt(600);
            System.out.println("aaa");
        	PowerUp powerUp = generarPowerUpRandom(x, y);
        	powerUp.setJuego(juego);
        	powerUp.setNivel(miNivel);
            miNivel.agregarPowerUp(powerUp);
            juego.registrarElemento(powerUp);
        }
    }

    private PowerUp generarPowerUpRandom(int x, int y) {
        int tipo = random.nextInt(2);
        switch (tipo) {  
            case 0: return miFabrica.crearPowerUpVidaExtra(x, y, null);
            case 1: return miFabrica.crearPowerUpVerde(x, y, null); 
             
            default : return miFabrica.crearPowerUpVidaExtra(x, y, null);
        } 
    }
}
