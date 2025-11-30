package ej6;

public class Tareas implements Runnable{
	
	private int id; 
	private static Marmita monitor = new Marmita(250);
	
	public Tareas (int id) {
		this.id=id;
	}
	
	public void run() {
		
		while(true) {
			if(id==1) {
			monitor.comer();
		}
			else {
				monitor.rellenar();
			}
			
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		
		
		
		
	}
	
	
	public static void main (String args[]) {
		
		for(int i=0; i<250; i++) { // muchos hilos del tipo1 (caníbales)
			Tareas tarea1 = new Tareas (1);
			Thread t1 = new Thread (tarea1);
			t1.start();

		}

		for(int i=0; i<250; i++) {
		Tareas tarea2 = new Tareas (2);
		Thread t2 = new Thread (tarea2); // solo 1 hebra del tipo 2 (el cocinero)
		t2.start();
	}
	
	}
}
