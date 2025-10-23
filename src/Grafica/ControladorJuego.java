package Grafica;

public interface ControladorJuego {
	
	public void controlarMovimiento();
	public void setDominio(int dominio);
	public void iniciarPartida();
	public void setMoviendoArriba(boolean b);
	public void setMoviendoAbajo(boolean b);
	public void setMoviendoDerecha(boolean b);
	public void setMoviendoIzquierda(boolean b);

}
