package Gabrielmendes;

import java.util.Scanner;  

public class GMR01 {
    public static void main(String[] args) {
    	
    	System.out.println(" ******************** ");
    	System.out.println("* Aluno: GABRIEL MENDES RODRIGUES - RA 0023495 ");
    	System.out.println(" Classe GMR01 - Descrição do programa... ");
    	System.out.println(" ******************** ");
       
    	Scanner input = new Scanner(System.in);  // Correto

        System.out.print("Digite um número: ");
        double numero = input.nextDouble();

        if (numero > 0) {
            System.out.println("O número é POSITIVO.");
        } else if (numero < 0) {
            System.out.println("O número é NEGATIVO.");
        } else {
            System.out.println("O número é ZERO.");
        }

        input.close();
    }
}

}
