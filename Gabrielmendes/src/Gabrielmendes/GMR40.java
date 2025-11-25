package Gabrielmendes;


	import java.util.Scanner;

	public class GMR40 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR40 - Ler números e mostrar o maior (até digitar negativo) ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);
	        int numero;
	        int maior = Integer.MIN_VALUE;

	        do {
	            System.out.print("Digite um número (negativo para sair): ");
	            numero = input.nextInt();

	            if (numero >= 0 && numero > maior) {
	                maior = numero;
	            }

	        } while (numero >= 0);

	        if (maior == Integer.MIN_VALUE) {
	            System.out.println(" Nenhum número positivo foi digitado.");
	        } else {
	            System.out.println(" O maior número digitado foi: " + maior);
	        }

	        input.close();
	    }
	}
}
