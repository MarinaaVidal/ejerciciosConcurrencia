package ej4;

public class Tareas implements Runnable{
	
	private int id;
	private static Buffer buffer = new Buffer();
	
	public Tareas (int id) {
	  this.id=id;
	}
	
	public void run() {
		
		while(true) {
			if(id==1) {
				buffer.escribir();
			}
			
			else {
				buffer.leer();
			}
			try {
				Thread.sleep(666);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
	public static void main (String args[]) {
		
		Tareas tarea1 = new Tareas(1); // hebras productoras
		Tareas tarea2 = new Tareas(2); // hebras consumidoras

		
		for(int i=0; i<1000; i++) {
			Thread t1= new Thread(tarea1);
			Thread t2= new Thread(tarea1);
			t1.start();
			t2.start();
		}
			
	}
}
