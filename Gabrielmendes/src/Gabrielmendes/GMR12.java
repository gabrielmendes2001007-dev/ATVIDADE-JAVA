package Gabrielmendes;


	import java.util.Scanner; 

	public class GMR12 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR12 - Programa que mostra a tabuada de um número usando FOR. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite um número para ver sua tabuada: ");
	        int numero = input.nextInt();

	        System.out.println("Tabuada do " + numero + ":");


	        for (int i = 1; i <= 10; i++) {
	            int resultado = numero * i;
	            System.out.println(numero + " x " + i + " = " + resultado);
	        }

	        System.out.println("Fim da tabuada!");
	        input.close(); 
	    }
	}
}
