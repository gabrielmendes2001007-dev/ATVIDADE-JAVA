package Gabrielmendes;


	import java.util.Scanner;

	public class GMR33 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR33 - Menu com opção de sair usando do...while ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);
	        int opcao;

	        do {
	            System.out.println("\n===== MENU =====");
	            System.out.println("1 - Mensagem");
	            System.out.println("2 - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = input.nextInt();

	            if (opcao == 1) {
	                System.out.println("💬 Você escolheu a mensagem!");
	            } else if (opcao == 2) {
	                System.out.println("👋 Saindo do programa... Até logo!");
	            } else {
	                System.out.println("⚠️ Opção inválida! Tente novamente.");
	            }

	        } while (opcao != 2);

	        input.close();
	    }
	}
}
