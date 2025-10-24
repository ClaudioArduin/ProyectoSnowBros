package Personajes;

public class InfoJugador {

	protected int vidas;
	
	public InfoJugador() {
		vidas=3;
	}
	
	public void restarVida() { vidas--; }
	
	public void sumarVida() { vidas++; }
	
	public int getVidas() { return vidas; }
}
