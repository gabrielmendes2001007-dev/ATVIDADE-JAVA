package Gabrielmendes;

public class GMR28 {
	
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR28 - Programa que soma os números pares entre 1 e 100. ");
	        System.out.println(" ******************** ");

	        int numero = 1;
	        int soma = 0;

	        while (numero <= 100) {
	            if (numero % 2 == 0) {
	                soma += numero;
	            }
	            numero++;
	        }

	        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);

	    }
	}
}
