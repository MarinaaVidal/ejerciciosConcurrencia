package ej12;

public class Tareas implements Runnable {
	
	private boolean jubilado;
	private int id;
	private static GestorMuseo mon = new GestorMuseo();
	
	public void run () {
		
		while(true) {
			if(id==1) {
			if(jubilado) {
				mon.entrarSalaJubilado();
			}
			else {
				mon.entrarSala();
			}
			
			mon.salirSala();
			}
			else {
				mon.notificarTemperatura(34);
			}
		}
		
	}
	public Tareas(int id) {
		this.id=id;
		
	}
	
	public static void main (String args[]) {
		
		Tareas t1 = new Tareas(1);
		Tareas t2= new Tareas(2);
		
		for(int i=0; i<1000; i++) {
			Thread personas = new Thread(t1);
			personas.start();
		}
		
		Thread medidoTemp = new Thread(t2);
		medidoTemp.start();
		
	}

	
}
