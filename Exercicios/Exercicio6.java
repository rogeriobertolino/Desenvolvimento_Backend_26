// Programa para calcular o IMC do usuário, onde o usuário informa seu peso e altura, e o programa retorna a classificação do IMC de acordo com a tabela de referência. MC < 18.5, Abaixo do peso, 18.5 até 24.9 Peso normal, 25 até 29.9 Sobrepeso, 30 ou mais Obesidade
package Exercicios;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe seu peso (kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Informe sua altura (m): ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf("Seu IMC é: %.2f%n", imc);

        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Classificação: Peso normal");
        } else if (imc >= 25 && imc <= 29.9) {
            System.out.println("Classificação: Sobrepeso");
        } else {
            System.out.println("Classificação: Obesidade");
        }

        scanner.close();
    }
}
