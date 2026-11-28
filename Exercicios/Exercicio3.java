// Criar progroma solicitando dois numeros do usuário e exibindo no terminal qual dos dois numeros é o maior, ou se são iguais.

package Exercicios;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = scanner.nextInt();

        if (num1 > num2) {
            System.out.println("O primeiro número é o maior.");
        } else if (num2 > num1) {
            System.out.println("O segundo número é o maior.");
        } else {
            System.out.println("Os números são iguais.");
        }

        scanner.close();
    }
}
