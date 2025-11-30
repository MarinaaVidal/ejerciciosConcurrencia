package ej10;

public class Puente { // el puente es el monitor que controla si un vehiculo puede entrar o no. 
	
	private int pesoTotal=0;
	private int numVehiculos=0;
	
	
	
	public int getPesoTotal() {
		return pesoTotal;
	}


	public void setPesoTotal(int pesoTotal) {
		this.pesoTotal = pesoTotal;
	}


	public int getNumVehiculos() {
		return numVehiculos;
	}


	public void setNumVehiculos(int numVehiculos) {
		this.numVehiculos = numVehiculos;
	}


	public synchronized void entrarPuente(int peso, boolean ambulancia) {
		 // si es una ambulancia entra siempre 
		
		while((pesoTotal>=15000 || numVehiculos>=10) && ambulancia==false) { // el vechiulo no puede entrar al puente.
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		// si ha podido entrar al puente porque no llega a su capacidad máxima:
		
		numVehiculos++;
		pesoTotal+=peso;
		System.out.println("he entrado en el puente, ahora hay: " + numVehiculos + " vehiculos y " + pesoTotal + " de peso");

		
	}
	
	
	public synchronized void salirPuente(int peso) {
		
		// los vehiculos pueden salir cuando quieran. 
	
		numVehiculos--; 
		pesoTotal=pesoTotal-peso;
		System.out.println("he salido del puente, ahora hay: " + numVehiculos + " vehiculos y " + pesoTotal + " de peso");

		notifyAll(); 
		
	}
	

}
