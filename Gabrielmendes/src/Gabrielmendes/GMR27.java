package Gabrielmendes;


	import java.util.Scanner;

	public class GMR27 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR27 - Programa que conta quantos números ímpares foram digitados. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        int contador = 1;
	        int impares = 0;
	        int numero;


	        while (contador <= 10) {
	            System.out.print("Digite o " + contador + "º número: ");
	            numero = input.nextInt();

	            if (numero % 2 != 0) {
	                impares++;
	            }

	            contador++;
	        }

	        System.out.println("\nVocê digitou " + impares + " números ímpares.");


	        input.close();
	    }
	}
}
