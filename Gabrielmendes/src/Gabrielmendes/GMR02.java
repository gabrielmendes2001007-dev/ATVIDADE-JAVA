package Gabrielmendes;

 
	import java.util.Scanner;
	public class GMR02 {
	
		public static void main(String[] args) {
			System.out.println(" ******************** ");
	    	System.out.println("* Aluno: GABRIEL MENDES RODRIGUES - RA 0023495 ");
	    	System.out.println(" Classe GMR01 - Descrição do programa... ");
	    	System.out.println(" ******************** ");
	    	
	    	Scanner input = new Scanner(System.in); 
	        System.out.println("Digite um numero: ");
	        int numero = input.nextInt();
	        
	        if(numero % 2 == 0) {
	        	System.out.println("O numero " + numero + " é PAR" );
	       }else {
	    	   System.out.println("O numero " + numero + " é IMPAR" );
	       }
	        
	        input.close();
	    	
		}

	}
}