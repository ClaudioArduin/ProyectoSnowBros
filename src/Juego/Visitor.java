package Juego;
import Personajes.*;


public interface Visitor  {
	  public void visitar(Bro b);
	  public void visitar(TrollAmarillo b);
	  public void visitar(TrollRojo b);
	  public void visitar(Calabaza b);
	  public void visitar(RanaDeFuego b);
	  public void visitar(Fantasma b);
	  public void visitar(Moghera moghera);
	  public void visitar(Kamakichi kamakichi);

    

}
  