// Criar progroma para concessão de desconto em compras, até 100 reais sem desconto, de 100 a 500 reais com 10% de desconto, acima de 500 reais com 15% de desconto. Devendo mostra o valor da compra, valor do desconto e valor final da compra.   

package Exercicios;

import java.util.Scanner; 

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valorCompra = scanner.nextDouble();

        double desconto = 0;
        if (valorCompra > 500) {
            desconto = valorCompra * 0.15;
        } else if (valorCompra > 100) {
            desconto = valorCompra * 0.10;
        }

        double valorFinal = valorCompra - desconto;

        System.out.println("Valor da compra: R$ " + String.format("%.2f", valorCompra));
        System.out.println("Valor do desconto: R$ " + String.format("%.2f", desconto));
        System.out.println("Valor final da compra: R$ " + String.format("%.2f", valorFinal));

        scanner.close();
    }
}
