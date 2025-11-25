package Gabrielmendes;

	import java.util.Scanner;  
	public class GMR05 {
	
	    public static void main(String[] args) {
	    	
	    	System.out.println(" ******************** ");
	    	System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495   ");
	    	System.out.println("* Classe GMR05 - Programa que calcula a média e verifica aprovação. ");
	    	System.out.println(" ******************** ");
	       
	    	Scanner input = new Scanner(System.in); 

	        System.out.print("Digite a primeira nota: ");
	        int nota1 = input.nextInt();

	        System.out.print("Digite a segunda nota: ");
	        int nota2 = input.nextInt();

	        System.out.print("Digite a terceira nota: ");
	        int nota3 = input.nextInt();


	        int media = (nota1 + nota2 + nota3) / 3;

	        System.out.println("Sua média foi: " + media);


	        if (media >= 60) {
	            System.out.println("Parabéns! Você foi APROVADO(A).");
	        } else if (media >= 40 && media < 60) {
	            System.out.println("Você está de RECUPERAÇÃO.");
	        } else {
	            System.out.println("você foi REPROVADO(A).");
	        }

	        input.close();
	    }
	}
}
