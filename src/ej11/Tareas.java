package ej11;

public class Tareas implements Runnable{
	private int id;

	
	private static Fabrica mon = new Fabrica();
		
	public Tareas(int id) {
		this.id=id;
	}
	
	
	public void run() {
		
		while(true) {
		if(id==3) {
		mon.FabricarlineaAzul();
		}
		else if( id==2) {
		mon.FabricarlineaRoja();
		}
		else if(id==1) {
		mon.realizamosPedido(5,4);
		}
		}
	}
	
	public static void main (String args[]) {
		Tareas pedido = new Tareas(1); // quitan las bolas necesarias para el pedido
		Tareas lineaRoja = new Tareas(2); // encargadas de fabricar
		Tareas lineaAzul= new Tareas(3); // encargadas de fabricar
		
		// lanzamos los threads que serán los encargados de realizar pedidos.
		
		for(int i=0; i<100; i++) {
			Thread t1 = new Thread(pedido);
			Thread t2 = new Thread(lineaRoja);
			Thread t3 = new Thread(lineaAzul);

			t1.start();
			t2.start();
			t3.start();

		}
		
		
		
	}

}
