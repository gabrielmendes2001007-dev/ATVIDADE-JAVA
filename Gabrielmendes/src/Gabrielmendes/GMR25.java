package Gabrielmendes;

	import java.util.Scanner;

	public class GMR25 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR25 - Programa que mostra a tabuada de um número de 1 a 10 usando while. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = input.nextInt();

	        int i = 1;

	        System.out.println("\nTabuada do " + numero + ":");


	        while (i <= 10) {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++; 
	        }

	        input.close();
	    }
	}
}
