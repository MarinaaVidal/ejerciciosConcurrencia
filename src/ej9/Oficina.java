package ej9;

public class Oficina { // es el monitor
	
	private int cola1=0; // hay dos colas y Andrés atiende a una u otra dependiendo de la que esté más llena.
	private int cola2=0;
	
	public synchronized void esperarVentanilla1() {
		    // siempre que entra se añade a la cola
		cola1++;
		
		while(cola1>0) { // si hay cola tiene que esperar a que le llegue su turno para ser atendido.
			try {
				wait();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		// si no hay cola (es el primero en llegar)
		System.out.println("me he añadido a la cola1 estoy esperando a ser atendido, la cola es de: " + cola1);
		notifyAll(); // despierta a Andrés
	}
	
     
      public synchronized void esperarVentanilla2() {
		
		cola2++; // siempre que entra se añade a la cola
		
		
		while(cola2>0) { // si hay cola tiene que esperar a que le llegue su turno para ser atendido.
			try {
				wait();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		// si no hay cola (es el primero en llegar)
		System.out.println("me he añadido a la cola2 estoy esperando a ser atendido, la cola es de: " + cola2);
		notifyAll(); // despierta a Andrés
	}
	
	
	public synchronized void atenderCiudadano() {
		
		while(cola1==0 && cola2==0) { // si no hay cola Andrés duerme
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		if(cola1>cola2) {
			cola1--; // atiende a la cola 1
			System.out.println("Andrés me ha atendido soy de la cola1, ahora la cola es de:" + cola1);
		}
		else {
			cola2--; // atiende a la cola2
			System.out.println("Andrés me ha atendido soy de la cola2, ahora la cola es de:" + cola2);

		}
		 notifyAll(); // sino no hay llamadas a ciudadanos y una vez han sido atendidos no llegan más
		
	}
	
	
	

}
