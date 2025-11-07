package Estrategias;

import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public abstract class EstrategiaDeMovimiento {
    public abstract void mover(Enemigo enemigo);
    public abstract int getClaveVisual();
    public abstract void recibirColisionConBro(Enemigo enemigo, Bro bro) ;
    public  void recibirGolpePared(Enemigo enemigo){}
    public void recibirGolpeParedDestructible(ParedDestructible pared, Enemigo e){}
    public void recibirGolpeConTrampa(Enemigo e) {}
    public void recibirImpactoDeNieve(Enemigo enemigo) {}
    public void recibirChoqueEnemigo(Enemigo bola, Enemigo enemigo) {}
    public void chocarConPlataforma(Enemigo enemigo) {
        enemigo.setY(enemigo.getY()-5);
        enemigo.setEnSuelo(true);
    }
    public void chocarConSensor(Enemigo enemigo){}
    public void chocarConSensorFinDeMapa(Enemigo enemigo){}
}