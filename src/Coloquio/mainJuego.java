package Coloquio;

import java.util.Scanner;
//import java.util.InputMismatchException;

public class mainJuego {

	 public static void generarRenglonL ()  {
			System.out.println("____________________________________________________________\n");
}
	 public static void generarRenglonC ()  {
			System.out.println("________________________\n");
}
	
	 public static void main(String[] args) {
			// TODO Auto-generated method stub
		 
		   Scanner scanner = new Scanner(System.in);
	 

	  int cont =1;
	  int n = (int)(Math.random() * 10) + 1;         // Habiamos hecho RANDOM del 0 al 1, investigué como hacerlo para
                                                  // numeros enteros
	  //for( int i = 0; i<=3; i++) {
	  //    int salir = i;                            Aqui quise dar uso al FOR como contador de intentos, para marcar el 
	  //    if (salir==2)                          final del juego, pero no lo pude hacer funcionar junto con DO-WHILE.
	    	                                       //  Utilicé otra forma de contar, para lograr lo que queria
	  //    generarRenglonL();  
	//	  System.out.println("Fin del juego.");
	//	  generarRenglonL();
	  
		  do {
			  
                System.out.println("\nIngresa y adivina el numero del 1 al 10.");
                
                generarRenglonC();
                
		           int elegido = scanner.nextInt();
		       //   elegido = ObtenerInt();
		      //    scanner.nextInt();
		          
		           generarRenglonC();
		           
		     	    if (n +1 ==elegido || n -1 ==elegido) {
	                System.out.println("Estas cerca de adivinar...");
	       
					}
					
		            else if (elegido ==n ) {
           System.out.println("Adivinaste!!");
           System.out.println("Felicitaciones!!");
           break;
		            }
					
		            else {
				    System.out.println("Estas lejos de adivinar...");
				   
					}
					
					System.out.println("Es tu intento: " + cont);
					
					generarRenglonL();
			
					 if (cont==3) {
						 System.out.println("Fin del juego."); 
						 
						 generarRenglonL();
					 }
					 
					 if (elegido>10) {
						 System.out.println("Numero fuera de rango."); 
						 break;
					 }
						 generarRenglonL();
					 
					 
					cont ++;	
					
	  } while (cont<4);
				  
	 }
}
		  
	
		
	//	private static int ObtenerInt() {
		//	int i = 0;
		//	while (i==0) {                                                 // no pude hacer funcionar try catch
			//	try {                                                  por si el usuario ingresaba una letra
				//	int nro = scanner.nextInt();
			//		i=nro;
				
			//	catch (InputMismatchException e) {
			//		System.out.println("Por favor ingrese un valor numérico");
			//		scanner.nextLine();
			//		System.out.println("Ingrese valor:");
				
			
			
		//	return i;
	
	 

                                     




