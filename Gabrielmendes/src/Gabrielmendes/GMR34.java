package Gabrielmendes;


	import java.util.Scanner;

	public class GMR34 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR34 - Pedir senha até acertar usando do...while ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);
	        int senha;

	        do {
	            System.out.print("Digite a senha: ");
	            senha = input.nextInt();

	            if (senha != 1111) {
	                System.out.println("Senha incorreta! Tente novamente.\n");
	            }

	        } while (senha != 1111);

	        System.out.println("Acesso liberado!");
	        input.close();
	    }
	}
}
