package Gabrielmendes;


	import java.util.Scanner; 

	public class GMR06 {
	    public static void main(String[] args) {
	    	
	    	System.out.println(" ******************** ");
	    	System.out.println("* Aluno: Gabriel Mendes Rodrigues  - RA 0023495   ");
	    	System.out.println("* Classe: GMR06 - Programa que verifica se o número é múltiplo de 3 e/ou 5. ");
	    	System.out.println(" ******************** ");
	       
	    	Scanner input = new Scanner(System.in); 

	        System.out.print("Digite um número inteiro: ");
	        int numero = input.nextInt();


	        if (numero % 3 == 0 && numero % 5 == 0) {
	            System.out.println("O número " + numero + " é múltiplo de 3 E de 5.");
	        } else if (numero % 3 == 0) {
	            System.out.println("O número " + numero + " é múltiplo de 3.");
	        } else if (numero % 5 == 0) {
	            System.out.println("O número " + numero + " é múltiplo de 5.");
	        } else {
	            System.out.println("O número " + numero + " NÃO é múltiplo de 3 nem de 5.");
	        }

	        input.close(); 
	    }
	}
}
