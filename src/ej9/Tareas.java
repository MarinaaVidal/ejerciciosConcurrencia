package ej9;

public class Tareas implements Runnable {
	
	private int id;
	private static Oficina mon = new Oficina();
	
	public Tareas(int id) {
		this.id=id;
	}
	
	public void run() {
		
		while(true) {
			if(id==1) {
			mon.esperarVentanilla1();
			mon.esperarVentanilla2();
			} else {
			mon.atenderCiudadano();
		}	
		}
		
	}
	
	public static void main (String args[]) {
		
		Tareas t1 = new Tareas(1);
		Tareas t2 = new Tareas(2);
		
		for(int i=0; i<1000; i++) {
			Thread ciudadanos = new Thread(t1);
			ciudadanos.start();
		}
		
		for(int i=0; i<1000; i++) {
		Thread Andres = new Thread(t2);
		Andres.start();
		}
		
	}

}
