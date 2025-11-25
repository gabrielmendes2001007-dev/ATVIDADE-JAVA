package Gabrielmendes;


	import java.util.Scanner;

	public class GMR35 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR35 - Número positivo obrigatório usando do...while ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);
	        int numero;

	        do {
	            System.out.print("Digite um número positivo: ");
	            numero = input.nextInt();

	            if (numero <= 0) {
	                System.out.println(" Número inválido! Tente novamente.\n");
	            }

	        } while (numero <= 0);

	        System.out.println(" Número aceito: " + numero);
	        input.close();
	    }
	}
}
