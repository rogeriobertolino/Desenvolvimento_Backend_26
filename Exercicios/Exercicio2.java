// Criar progroma para verificação de maioridade, solicitando a idade do usuário e exibindo no Terminal a mensagem "Menor de idade" para idade menor de 18 anos, "Maior idade" para idade maior ou igual a 18 anos.
package Exercicios;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        if (idade < 18) {
            System.out.println("Menor de idade");
        } else {
            System.out.println("Maior idade");
        }

        scanner.close();
    }
}
