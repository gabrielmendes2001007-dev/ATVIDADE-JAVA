package Gabrielmendes;


	import java.util.Scanner;

	public class GMR32 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR32 - Tabuada de um número usando do...while ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = input.nextInt();

	        int i = 1;

	        do {
	            System.out.println(numero + " x " + i + " = " + (numero * i));
	            i++;
	        } while (i <= 10);

	        input.close();
	    }
	}
}
