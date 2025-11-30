package ej12;

public class GestorMuseo {
	
	private int numPersonas=0;
	private double temp;
	
	// lo invoca cualquier persona
	public synchronized void entrarSala() {
		
		while(temp>30 && numPersonas>=35) { // para temperatura mayor que 30 solo caben 35 personas
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		while(temp<30 && numPersonas>=50) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		// si consigue entrar:
		
		numPersonas++;
		System.out.println("he entrado a la sala, ahora el número de personas que hay dentro es: " + numPersonas);
	}
	
	// lo invocan los jubilados
	public synchronized void entrarSalaJubilado() {
		
		while(temp>30 && numPersonas>=35) { // para temperatura mayor que 30 solo caben 35 personas
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		while(temp<30 && numPersonas>=50) { // si la temperatura es menor que 30 la capacidad es de 50 personas
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		numPersonas++;
		System.out.println("acaba de entrar un jubilado, ahora el numero de personas es: " + numPersonas);

		
	}
	
	
	public synchronized void salirSala() {
		numPersonas--;
		System.out.println("acabo de salir de la sala, ahora hay: " + numPersonas + " personas");
		notifyAll();
		
	}

	
	public void notificarTemperatura(int temp) {
		System.out.println(temp);
	}

}
