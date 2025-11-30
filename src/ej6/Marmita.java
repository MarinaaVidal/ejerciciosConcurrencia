package ej6;

public class Marmita { // es el monitor. 
	
	private int raciones=45;
    private int capacidadMaxima;
    public boolean cocineroAvisado;
    
    public Marmita(int capacidadMaxima) {
    	this.capacidadMaxima=capacidadMaxima;
    }
    
    public synchronized void comer() {
    	
    	while(raciones==0 || cocineroAvisado) { // debe esperar a que el cocinero termine de rellenar la marmita 
    		try {
    			wait();
    		} catch (InterruptedException e) {
    			e.printStackTrace();
    			System.out.println("estoy esperando para comer");
    		}
    	}
    	
    	
    	
    	raciones--;
    	notifyAll();
    	System.out.println("acabo de comer quedan: " + raciones + " raciones");
    }
    
    
    public synchronized void rellenar() {
    	
    	while(raciones!=0) {
    		try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    	}
    	
    	raciones=capacidadMaxima; // lo rellena del todo
    	cocineroAvisado=false; 
    	notifyAll(); // avisa a los caníbales de que pueden comer.
    
    }

}
