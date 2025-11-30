package ej1;

/*
 * Cree un programa en el que un conjunto de hebras acceden a un único recurso compartido:
un número entero (realmente, podría ser cualquier tipo de dato). Estas hebras pueden ser de uno
de los siguientes dos tipos:
Lectora: Lee una vez el entero y lo imprime por pantalla.
Escritora: Sustituye el entero por otro valor entero generado aleatoriamente, entre 0 y
10.000.
El número y tipo de cada hebra deberá ser configurable, ya sea mediante argumentos del
método main() o mediante atributos estáticos de una clase. Su programa deberá permitir que:
Varias hebras lectoras accedan al entero al mismo tiempo.
Impedir que, cuando una hebra escritora está accediendo al entero, ninguna otra hebra (de
ninguno de los dos tipos) acceda al entero.
 */

public class Tareas implements Runnable{
	
	public int id;
	public static int numLectoras=300;
	public static int numEscritoras=30; 
	
	public static Monitor mon = new Monitor();
	
	public Tareas (int id) { // para configurar el tipo de hebra
		this.id=id;
	}
   
	public void run() {
		
		while(true) {
			try {
                if (id == 1) {
                    mon.leer();
                } else {
                    mon.escribir();
                }
               
                // Añadimos un tiempo de espera para simular trabajo externo y no saturar la CPU
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return; // Termina el hilo si es interrumpido
            }
		}
	}
	
	public static void main (String args[]) {
	
		//lanzamos las hebras:
		
	for(int i=0; i<numLectoras; i++) {
		Tareas tarea1 = new Tareas(1);
		Thread t1 = new Thread(tarea1);
		t1.start();
	}
	
	for(int i=0; i<numEscritoras; i++) {
		Tareas tarea2 = new Tareas(2);
		Thread t2 = new Thread(tarea2);
		t2.start();
	}

	}
	

}
