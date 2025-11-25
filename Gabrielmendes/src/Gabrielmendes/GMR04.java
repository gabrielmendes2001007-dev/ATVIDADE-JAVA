package Gabrielmendes;

import java.util.Scanner; 

public class GMR04 {
	 public static void main(String[] args) {
	    	
	    	System.out.println(" ******************** ");
	    	System.out.println("* Aluno: Gabriel Mendes Rodrigues   - RA 0023495 ");
	     ");
	    	System.out.println("* Classe GMR04 - Programa que verifica se a pessoa pode votar. ");
	    	System.out.println(" ******************** ");
	       
	    	Scanner input = new Scanner(System.in);  

	        System.out.print("Digite sua idade: ");
	        int idade = input.nextInt();


	        if (idade < 16) {
	            System.out.println("Você AINDA NÃO PODE votar.");
	        } else if (idade >= 16 && idade < 18 || idade > 70) {
	            System.out.println("O voto é OPCIONAL.");
	        } else {
	            System.out.println("O voto é OBRIGATÓRIO.");
	        }

	        input.close(); 
	    }
	}
}
