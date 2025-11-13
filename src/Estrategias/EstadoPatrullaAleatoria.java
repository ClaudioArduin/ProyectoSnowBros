package Estrategias;
import java.util.Random;
import Personajes.Bro;
import Personajes.Jefe;
public class EstadoPatrullaAleatoria extends EstadoBasico{
	protected int DISTANCIA_SALTO = 250;
	protected int vida;
    protected static final int LIMITE_SUPERIOR_PANTALLA = 0; 
    protected static final int LIMITE_INFERIOR_PANTALLA = 600;
	protected int tiempoEstrategia=200;
	protected int yDestino;
	protected int posicionMin=400;
	protected int posicionMax = 700;
	protected Jefe enemigo;
	protected boolean saltando=false;
	protected int direccionY;
	protected Random random = new Random();
    protected int ciclosParaDecision = 100;

	public EstadoPatrullaAleatoria(Jefe d, int vida) {
		enemigo=d;
		this.vida=vida;
	}

	@Override
	public void mover() {
		if (saltando) {
            
            
            // Moverse Hacia Abajo
            if (direccionY == 1 && enemigo.getY() < yDestino) {
                enemigo.setY(enemigo.getY() + enemigo.getVelocidadY());
                if (enemigo.getY() >= yDestino) finalizarSalto();
            }
            // Moverse Hacia Arriba
            else if (direccionY == -1 && enemigo.getY() > yDestino) {
                enemigo.setY(enemigo.getY() - enemigo.getVelocidadY());
                if (enemigo.getY() <= yDestino) finalizarSalto();
            }
            // Si el destino es inválido o se alcanzó
            else {
                finalizarSalto();
            }

        } else {
           
            
            //  Lógica de Patrulla Horizontal
            int nuevaX = enemigo.getX() + (enemigo.getVelocidadX() * enemigo.getDireccion());
            
            if (nuevaX >= posicionMax) {
                nuevaX = posicionMax;
                enemigo.cambiarDireccion();
            } else if (nuevaX <= posicionMin) {
                nuevaX = posicionMin;
                enemigo.cambiarDireccion();
            }
            enemigo.setX(nuevaX);
            
            
            if (!enemigo.estaEnSuelo()) {
                enemigo.setY(enemigo.getY() + 20);
            }

            
            ciclosParaDecision--;
            if (ciclosParaDecision <= 0) {
                decidirSiguienteAccion();
                ciclosParaDecision = 100 + random.nextInt(100); 
            }
        }
    }
	

	private void decidirSiguienteAccion() {
        if (random.nextBoolean()) { 
            enemigo.disparar();
        } else {
            saltar();
        }
    }

    private void saltar() {
        int direccionY = random.nextBoolean() ? 1 : -1; // 1=Abajo, -1=Arriba
        int proxYDestino = enemigo.getY() + (direccionY * DISTANCIA_SALTO);
        
        
        if (proxYDestino < LIMITE_INFERIOR_PANTALLA && proxYDestino > LIMITE_SUPERIOR_PANTALLA) { 
            this.yDestino = proxYDestino;
            this.direccionY = direccionY;
            saltando = true;
            enemigo.setEnSuelo(false);
        }
        
    }
    
    private void finalizarSalto() {
        saltando = false;
    }
	
	@Override
	public void recibirColisionConBro(Bro bro) {
		bro.disminuirVida();
		bro.setX(0);
		bro.setY(0);
		
	}

	@Override
	public void chocarConPlataforma() {
		if(!saltando){
			enemigo.setY(enemigo.getY()-20);
            enemigo.setEnSuelo(true);
        }
		
	}
	public void recibirGolpePared() {
        enemigo.cambiarDireccion();
	}
	
	public void recibirImpactoDeNieve(int danio) {
		vida-=danio;
		if(vida <=0) {
			enemigo.setEstadoVisual(3);
			enemigo.setEstado(new EstadoCongelado(enemigo));
		}
	}
}
