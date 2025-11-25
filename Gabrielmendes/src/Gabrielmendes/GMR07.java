package Gabrielmendes;


	import java.util.Scanner; 

	public class GMR07 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA  0023495 ");
	        System.out.println("* Classe GMR07 - Programa que verifica se três lados formam um triângulo. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite o primeiro lado: ");
	        int lado1 = input.nextInt();

	        System.out.print("Digite o segundo lado: ");
	        int lado2 = input.nextInt();

	        System.out.print("Digite o terceiro lado: ");
	        int lado3 = input.nextInt();


	        if (lado1 < lado2 + lado3 && lado2 < lado1 + lado3 && lado3 < lado1 + lado2) {
	            System.out.println("Os lados formam um triângulo!");


	            if (lado1 == lado2 && lado2 == lado3) {
	                System.out.println("Tipo: Triângulo Equilátero (todos os lados iguais).");
	            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
	                System.out.println("Tipo: Triângulo Isósceles (dois lados iguais).");
	            } else {
	                System.out.println("Tipo: Triângulo Escaleno (todos os lados diferentes).");
	            }

	        } else {
	            System.out.println("Os lados NÃO formam um triângulo.");
	        }

	        input.close(); 
	    }
	}
}
