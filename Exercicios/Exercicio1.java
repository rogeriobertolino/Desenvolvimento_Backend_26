// Criar programa para solicitar o nome do usuário e exibir no Terminal a mensagem "Olá, [nome do usuário]!".

package Exercicios;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Olá, " + nome + "!");

        scanner.close();
    }
}
