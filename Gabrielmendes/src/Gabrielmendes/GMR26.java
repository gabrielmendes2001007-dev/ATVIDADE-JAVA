package Gabrielmendes;


	import java.util.Scanner;

	public class GMR26 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR26 - Programa que verifica se um número é primo usando while. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = input.nextInt();

	        int i = 1;
	        int divisores = 0;


	        while (i <= numero) {
	            if (numero % i == 0) {
	                divisores++;
	            }
	            i++;
	        }


	        if (divisores == 2) {
	            System.out.println(numero + " é um número PRIMO.");
	        } else {
	            System.out.println(numero + " NÃO é um número primo.");
	        }

	        input.close();
	    }
	}
}
