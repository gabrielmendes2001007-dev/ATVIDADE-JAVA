package Gabrielmendes;


	import java.util.Scanner;

	public class GMR29 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR29 - Programa que conta quantos dígitos tem um número positivo. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número positivo: ");
	        int numero = input.nextInt();

	        if (numero < 0) {
	            System.out.println("Por favor, digite um número positivo!");
	        } else {
	            int contador = 0;
	            int temp = numero;

	            while (temp > 0) {
	                temp = temp / 10; 
	                contador++;
	            }


	            if (numero == 0) {
	                contador = 1;
	            }

	            System.out.println("O número " + numero + " tem " + contador + " dígito(s).");
	        }

	        input.close();
	    }
	}
}
