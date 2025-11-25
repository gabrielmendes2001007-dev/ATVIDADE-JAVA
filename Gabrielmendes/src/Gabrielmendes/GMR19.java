package Gabrielmendes;

	import java.util.Scanner;

	public class GMR19 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR19 - Programa que verifica se um número é primo. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = input.nextInt();

	        int divisores = 0;


	        for (int i = 1; i <= numero; i++) {
	            if (numero % i == 0) {
	                divisores++;
	            }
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
