package Gabrielmendes;


	import java.util.Scanner;

	public class GMR30 {
	    public static void main(String[] args) {

	        System.out.println(" ******************** ");
	        System.out.println("* Aluno: Gabriel Mendes Rodrigues - RA 0023495 ");
	        System.out.println("* Classe GMR30 - Programa com menu até o usuário escolher sair. ");
	        System.out.println(" ******************** ");

	        Scanner input = new Scanner(System.in);
	        int opcao = 0;

	        while (opcao != 4) {
	            System.out.println("\n===== MENU PRINCIPAL =====");
	            System.out.println("1 - Dizer Olá");
	            System.out.println("2 - Mostrar a data de hoje");
	            System.out.println("3 - Exibir uma mensagem motivacional");
	            System.out.println("4 - Sair");
	            System.out.print("Escolha uma opção: ");
	            opcao = input.nextInt();

	            switch (opcao) {
	                case 1:
	                    System.out.println(" Olá, Karina! Seja bem-vinda!");
	                    break;
	                case 2:
	                    System.out.println(" Hoje é um ótimo dia para aprender Java!");
	                    break;
	                case 3:
	                    System.out.println(" Você é capaz de conquistar qualquer coisa!");
	                    break;
	                case 4:
	                    System.out.println("Encerrando o programa... Até mais!");
	                    break;
	                default:
	                    System.out.println("Opção inválida! Tente novamente.");
	            }
	        }

	        input.close();
	    }
	}
}
