package Gabrielmendes;


	import java.util.Scanner; 

	public class GMR09 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR09 - Programa que mostra três números em ordem crescente. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);  

	        System.out.print("Digite o primeiro número: ");
	        int n1 = input.nextInt();

	        System.out.print("Digite o segundo número: ");
	        int n2 = input.nextInt();

	        System.out.print("Digite o terceiro número: ");
	        int n3 = input.nextInt();

	        int menor, meio, maior;


	        if (n1 <= n2 && n1 <= n3) {
	            menor = n1;
	            if (n2 <= n3) {
	                meio = n2;
	                maior = n3;
	            } else {
	                meio = n3;
	                maior = n2;
	            }
	        } else if (n2 <= n1 && n2 <= n3) {
	            menor = n2;
	            if (n1 <= n3) {
	                meio = n1;
	                maior = n3;
	            } else {
	                meio = n3;
	                maior = n1;
	            }
	        } else {
	            menor = n3;
	            if (n1 <= n2) {
	                meio = n1;
	                maior = n2;
	            } else {
	                meio = n2;
	                maior = n1;
	            }
	        }

	        System.out.println("Números em ordem crescente: " + menor + ", " + meio + ", " + maior);

	        input.close(); 
	    }
	}
}
