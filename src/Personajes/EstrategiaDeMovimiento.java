package Personajes;

public abstract class EstrategiaDeMovimiento {
    public abstract void mover(Personaje personaje);
    public abstract int getClaveVisual();
    public abstract void cambiarDireccion();
}