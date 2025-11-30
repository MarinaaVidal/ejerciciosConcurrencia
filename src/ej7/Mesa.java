package ej7;

public class Mesa {
	
	private boolean tabaco;
	private boolean cerilla;
	private boolean papel; 
	
	public Mesa () {
		this.cerilla=false;
		this.papel=true;
		this.tabaco=true;
	}

	public synchronized void liarCigarrillo() {
		
		while(cerilla==false && papel==false || cerilla==false && tabaco==false || papel==false && tabaco==false){
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} // los fumadores no pueden liarse ningún cigarro si faltan más de dos componentes. 
		}
		
			if(cerilla==true && papel==true) {
				System.out.println("el fumador 1 se lia un cigarro");
				cerilla=false;
				papel=false;
				notifyAll();
			}
			else if(cerilla==true && tabaco==true) {
				System.out.println("el fumador 3 se lia un cigarro");
                 cerilla=false;
                 tabaco=false;
                 notifyAll();
			}
			else if(tabaco==true&& papel ==true){
				System.out.println("el fumador 2 se lia un cigarro");
                papel=false;
                tabaco=false;
                notifyAll();
			}
			
		}
	
	public synchronized void rellenarMesa() {
	
		while(cerilla && papel || cerilla && tabaco|| papel && tabaco) { // mientras haya material en la mesa.
			try {
				wait(); // el estanquero duerme
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		// pone a true otra vez los elementos que hayan cogido.
		if(papel==false) {
		papel=true;
		}
		if(tabaco==false) {
		tabaco=true;
		}
		if(cerilla==false) {
		cerilla=true;
		}
		
		System.out.println("el estanquero hay relleando la mesa");
		
		notifyAll();
	}
		
	}

	

