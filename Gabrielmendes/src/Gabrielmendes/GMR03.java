package Gabrielmendes;

import java.util.Scanner; 

public class GMR03 {
    public static void main(String[] args) {
    	
    	System.out.println(" ******************** ");
    	System.out.println("* Aluno: GABRIEL MENDES RODRIGUES - RA 0023495 ");
    	System.out.println("* Classe GMR03 - Programa que verifica o maior de dois números. ");
    	System.out.println(" ******************** ");
       
    	Scanner input = new Scanner(System.in); 

        System.out.print("Digite o primeiro número: ");
        int numero1 = input.nextInt();

        System.out.print("Digite o segundo número: ");
        int numero2 = input.nextInt();

 
        if (numero1 > numero2) {
            System.out.println("O maior número é: " + numero1);
        } else if (numero2 > numero1) {
            System.out.println("O maior número é: " + numero2);
        } else {
            System.out.println("Os dois números são IGUAIS.");
        }

        input.close();
    }
}