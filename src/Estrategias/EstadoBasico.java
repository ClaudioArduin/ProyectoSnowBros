package Estrategias;

import Obstaculos.Escalera;
import Obstaculos.ParedDestructible;
import Personajes.Bro;
import Personajes.Enemigo;

public abstract class EstadoBasico {
	
	public abstract void mover();
    public abstract int getClaveVisual();
    public abstract void recibirColisionConBro(Bro bro) ;
    public  void recibirGolpePared(){}
    public void recibirGolpeParedDestructible(ParedDestructible pared){}
    public void recibirGolpeConTrampa() {}
    public void recibirImpactoDeNieve(int dano) {}
    public void recibirChoqueEnemigo(Enemigo bola, Enemigo enemigo) {}
    public void chocarConSensor(){}
    public void chocarConEscalera(Escalera escalera){}
    public void chocarConSensorFinDeMapa(Enemigo enemigo){}
    public abstract void chocarConPlataforma();
}