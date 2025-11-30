package ej11;

public class Fabrica {
	
	private int capacidadMaxima=50; // solo se pueden fabricar hasta 50 bolas rojas
	private int numRojas=0;
	private int numAzules=0;
	
	public synchronized void FabricarlineaRoja() {
		
		while(numRojas>=capacidadMaxima) { // no hay más espacio para fabricar
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		numRojas++;
		System.out.println("fabricamos una bola roja, ahora hay: " + numRojas);
		notifyAll(); 
		
	}
	
	public synchronized void FabricarlineaAzul() {
		while(numAzules>=capacidadMaxima) { // no hay más espacio para fabricar
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		numAzules++;
		System.out.println("fabricamos una bola azul, ahora hay: " + numAzules);
		notifyAll(); 
		
	}
	
	
	public synchronized void realizamosPedido(int numRojasNecesarias, int numAzulesNecesarias) {
		
		while(numRojasNecesarias>numRojas || numAzulesNecesarias> numAzules) { // si no hay bolas suficientes espera porque no las puede extraer.
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		}
		
		// se extraen las bolas.
		
		numRojas-=numRojasNecesarias;
		numAzules-=numAzulesNecesarias;
		System.out.println("realizamos el pedido, he extraido " + numRojasNecesarias + " bolas rojas y" + numAzulesNecesarias + " bolas azules");
		notifyAll();
		
	}
	

}
