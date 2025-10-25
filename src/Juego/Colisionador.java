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
    public void chocar (Colisionable colisionable);
    
   
}
