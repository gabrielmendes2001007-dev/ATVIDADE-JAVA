package Gabrielmendes;

	import java.util.Scanner;

	public class GMR24 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495");
	        System.out.println("* Classe GMR24 - Programa que continua pedindo números até o usuário digitar um positivo. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        int numero;


	        do {
	            System.out.print("Digite um número (positivo para encerrar): ");
	            numero = input.nextInt();

	            if (numero <= 0) {
	                System.out.println("Número não é positivo. Tente novamente!\n");
	            }

	        } while (numero <= 0);

	        System.out.println("Número positivo digitado! Programa encerrado.");
	        input.close();
	    }
	}
}
