package Juego;

import Obstaculos.Trampa;
import Personajes.Bro;
import Personajes.Calabaza;
import Personajes.Fantasma;
import Personajes.RanaDeFuego;
import Personajes.TrollAmarillo;
import Personajes.TrollRojo;
import Plataforma.Plataforma;

public interface Colisionador {
    public void chocar (Bro bro);
    public void chocar (Plataforma plataforma);
    /* 
    public void chocar (TrollRojo trollRojo);
    public void chocar (TrollAmarillo trollAmarillo);
    public void chocar (Calabaza calabaza);
    public void chocar (RanaDeFuego ranaDeFuego);
    public void chocar (Fantasma fantasma);
    public void chocar (Jefe jefe);
    public void chocar (Trampa trampa);
    */
   
}
