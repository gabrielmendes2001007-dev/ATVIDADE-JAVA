package Gabrielmendes;

	import java.util.Scanner;

	public class GMR23 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR23 - Programa que pede a senha até o usuário acertar. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);

	        final String SENHA_CORRETA = "1234";
	        String senhaDigitada = "";


	        while (!senhaDigitada.equals(SENHA_CORRETA)) {
	            System.out.print("Digite a senha: ");
	            senhaDigitada = input.nextLine();

	            if (!senhaDigitada.equals(SENHA_CORRETA)) {
	                System.out.println("Senha incorreta! Tente novamente.\n");
	            }
	        }

	        input.close();
	    }
	}
}
