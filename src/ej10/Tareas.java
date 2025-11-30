package ej10;

public class Tareas implements Runnable{
	
	private int peso;
	private boolean ambulancia;
	private static Puente mon = new Puente();
	
	public Tareas( ) {
		
	}
	
	public void run() {
		
				mon.entrarPuente(25, false);
		
				mon.salirPuente(50);
			}
	
	
	
	public static void main (String args[]) {
		
		Tareas t1 = new Tareas();
		
		for(int i=0; i<1000; i++) {
			Thread coches = new Thread(t1);
			coches.start();
		}
		
		
	}

}
