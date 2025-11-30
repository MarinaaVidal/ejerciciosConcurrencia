package ej1;

public class Monitor {
	
	private static Integer num; // el monitor es el que tiene el acceso compartido al que van a acceder los dos tipos de hebras.
	private int numLectores = 0; 
    private boolean escribiendo = false; // si está escribiendo, debe esperar a leer hasta que termine de escribir
    
    
       public synchronized void accesoLectura() {
    	   
    	   while(num==null || escribiendo) {
    		   try {
				wait();
			   } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			   }
    	   }
    	   
    	   numLectores++; // se ha accedido a la lectura
    	   System.out.println("se ha empezado a leer");
   	   
       }
       
       public synchronized void terminaLectura() {
  
    	   numLectores--;
    	   notifyAll(); // avisamos a las hebras que estaban esperando para escribir que está vacío.
    	   
    	   System.out.println("se ha terminado la lectura");
       }
       
    
	   public void leer() {
		  
		   accesoLectura();
		   
		   System.out.println("La variable vale: " + num);
		   
		   terminaLectura();  
	
		}
	   
	   
	   public void escribir() {
		   
		   accesoEscritura();
		   
		   num=(int) (Math.random() * 10000); 
		   
		   terminaEscritura();
		   
	   }
	   
	
	
	  public synchronized void accesoEscritura() {
		  
		  while(escribiendo || numLectores!=0) { // solo puede acceder a la escritura si no hay nadie escribiendo ni leyendo
			  try {
				wait();
			  } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  }
		  }
		  
		  escribiendo=true; // accede a la escritura.
		  System.out.println("ha accedido a la escritura");
		
	  } 
	
    
	  public synchronized void terminaEscritura() {
		  
		  escribiendo=false; // ha terminado de escribir
		  notifyAll(); // avisamos a todas las hebras.
		  
		  System.out.println("ha terminado de escribir");
		
   	  }
	
	
	
}
