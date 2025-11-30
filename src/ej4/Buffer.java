package ej4;

public class Buffer { // el buffer es el monitor.
	
	private static Integer [] array = new Integer [10]; // array de 10 posiciones sobre el que pueden escribir o leer datos. 
	private int ocupadas=0; // lleva el recuento de cuántas casillas del buffer están ocupadas. 
	
	
	public synchronized void escribir() {
		
		while(ocupadas==array.length) { // si están todas las casillas ocupadas no se puede escribir.
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	    int valor = (int)Math.random()*10000;
		array[ocupadas]=valor; // siempre se escribe al final, luego la posicion en la que debemos escribir se corresponde con la primera que no está ocupada.
		
		ocupadas++;
		notifyAll(); //
	}
	
	
	public synchronized int leer() {
		
		while(ocupadas==0) { // si no hay ningun dato que leer espera
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		int valorALeer = array[0];
		array[0]=null; // lo eliminamos
		
		// desplazamos el resto de posiciones: 
		
		for (int i = 0; i < ocupadas - 1; i++) {
	        array[i] = array[i + 1];
	    }
	    array[ocupadas - 1] = null;
		
		ocupadas--;
		return valorALeer;	
	}
	

}
