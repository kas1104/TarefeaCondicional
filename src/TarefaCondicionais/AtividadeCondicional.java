package TarefaCondicionais;

import java.util.Scanner;

public class AtividadeCondicional {
    public static void main(String[] args){
            int num1, num2;
            Scanner sc = new Scanner(System.in);

            System.out.println("Digite um numero: ");
            num1 = sc.nextInt();

            System.out.println("\n Digite outro numero: ");
            num2 = sc.nextInt();

            System.out.println("Os numeros que você digitou são: " + num1 + ", " + num2);

            if(num1 < num2){
                System.out.println("O maior numero entre os dois é: " + num2 + ". E o menor é: " + num1);
            }
            else if(num1 > num2){
                System.out.println("O maior numero entre os dois é: " + num1 + ". E o menor é: " + num2);
            }
    }
}
