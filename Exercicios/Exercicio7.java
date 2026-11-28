// Sistema de atendimento bancário, onde o usuário informa o saldo inicial da conta e escolhe entre consultar saldo, depositar, sacar ou sair.
package Exercicios;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o saldo inicial da conta: ");
        double saldo = scanner.nextDouble();

        int opcao;

        // Repete o menu até o usuário escolher a opção 4 - Sair
        do {
            System.out.println();
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                    break;
                case 2:
                    System.out.print("Informe o valor do depósito: ");
                    double deposito = scanner.nextDouble();

                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito realizado com sucesso");
                    } else {
                        System.out.println("Valor inválido");
                    }
                    break;
                case 3:
                    System.out.print("Informe o valor do saque: ");
                    double saque = scanner.nextDouble();

                    if (saque <= 0) {
                        System.out.println("Valor inválido");
                    } else if (saque > saldo) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldo -= saque;
                        System.out.println("Saque realizado com sucesso");
                    }
                    break;
                case 4:
                    System.out.println("Programa encerrado");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao != 4);

        scanner.close();
    }
}
