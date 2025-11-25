package Gabrielmendes;

	import java.util.Scanner;

	public class GMR22 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR22 - Programa que soma números até o usuário digitar 0. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        int numero;
	        int soma = 0;

	        System.out.println("Digite números para somar (digite 0 para encerrar):");


	        while (true) {
	            numero = input.nextInt();

	            if (numero == 0) {
	                break; 
	            }

	            soma += numero; 
	        }

	        System.out.println("A soma dos números digitados é: " + soma);

	        input.close();
	    }
	}
}
