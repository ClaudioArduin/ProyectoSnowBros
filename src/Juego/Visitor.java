package Juego;
import Personajes.*;


public interface Visitor  {
	  public void visitar(Bro b);
	  public void visitar(TrollAmarillo b);
	  public void visitar(TrollRojo b);
	  public void visitar(Calabaza b);
	  public void visitar(RanaDeFuego b);
	  public void visitar(Fantasma b);
<<<<<<< HEAD
	  public void visitar(Kamakichi b);
	  public void visitar(Moghera b);
=======
	  public void visitar(Moghera moghera);
	  public void visitar(Kamakichi kamakichi);

>>>>>>> branch 'main3' of https://github.com/2025-Proyectos-TdP-2C/p-comision-08.git
    

}
  