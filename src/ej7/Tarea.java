package ej7;

public class Tarea implements Runnable{
	
	private boolean tabaco;
	private boolean cerilla;
	private boolean papel; 
	private static Mesa monitor = new Mesa(); // creamos el monitor
	
	
	public Tarea (boolean tabaco, boolean cerilla, boolean papel) {
		this.cerilla=cerilla;
		this.tabaco=tabaco;
		this.papel=papel;
	}
	
	public void run() {
		
		while(true) {
			if(tabaco==false||cerilla==false||papel==false) { //  caso para los fumadores
				monitor.liarCigarrillo();
			}
			else { // para el estanquero
				monitor.rellenarMesa();
			}
		}
	}
	 
	
	// creamos 4 hilos: 3 fumadores y el estanquero.
	
	public static void main (String args[]) {
	Tarea fumador1 = new Tarea (true, false, false);
	Tarea fumador2 = new Tarea (false, true, false);
	Tarea fumador3 = new Tarea (false, false, true);
	Tarea estanquero = new Tarea (true, true, true);
	
    Thread t1 = new Thread(fumador1);
    Thread t2= new Thread(fumador2);
    Thread t3 = new Thread (fumador3);
    Thread t4 = new Thread (estanquero);
    
	t1.start();
	t2.start();
	t3.start();
	t4.start();
	
	}	
}
