
package Exercicios;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalPedido = 0.0;
        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {
            System.out.println("\nCardápio:");
            System.out.println("1 - Hambúrguer R$ 20,00");
            System.out.println("2 - Pizza R$ 35,00");
            System.out.println("3 - Cachorro-quente R$ 15,00");
            System.out.println("4 - Refrigerante R$ 8,00");

            System.out.print("Escolha um item do cardápio (1-4): ");
            int escolha = scanner.nextInt();

            String item = "";
            double valor = 0.0;

            switch (escolha) {
                case 1:
                    item = "Hambúrguer";
                    valor = 20.00;
                    break;

                case 2:
                    item = "Pizza";
                    valor = 35.00;
                    break;

                case 3:
                    item = "Cachorro-quente";
                    valor = 15.00;
                    break;

                case 4:
                    item = "Refrigerante";
                    valor = 8.00;
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

            if (valor > 0) {
                System.out.print("Digite a quantidade: ");
                int quantidade = scanner.nextInt();

                if (quantidade > 0) {
                    double subtotal = valor * quantidade;
                    totalPedido += subtotal;

                    System.out.println("Item: " + item);
                    System.out.println("Quantidade: " + quantidade);
                    System.out.printf("Subtotal: R$ %.2f%n", subtotal);
                } else {
                    System.out.println("Quantidade inválida.");
                }
            }

            System.out.print("Deseja adicionar outro item? (S/N): ");
            continuar = scanner.next();
        }

        System.out.printf("%nTotal do pedido: R$ %.2f%n", totalPedido);
        System.out.println("Pedido finalizado!");

        scanner.close();
    }
}