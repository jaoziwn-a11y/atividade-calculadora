import java.util.Scanner;

public class calculadora {

    // Método de soma
    public static double somar(double a, double b) {
        return a + b;
    }

    // Método de subtração
    public static double subtrair(double a, double b) {
        return a - b;
    }

    // Método de multiplicação
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    // Método de divisão (com tratamento de erro)
    public static Double dividir(double a, double b) {
        if (b == 0) {
            return null; // divisão inválida
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("=== CALCULADORA JAVA ===");

        // Loop para permitir várias operações
        do {
            // Solicita os números
            System.out.print("Digite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();

            // Exibe o menu
            System.out.println();
            System.out.println("Escolha a operação:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = scanner.nextInt();
            double resultado;
            boolean operacaoValida = true;

            // Processa a opção usando switch
            switch (opcao) {
                case 1:
                    resultado = somar(numero1, numero2);
                    System.out.printf("Resultado: %.2f%n", resultado);
                    System.out.println("Operação realizada com sucesso!");
                    break;

                case 2:
                    resultado = subtrair(numero1, numero2);
                    System.out.printf("Resultado: %.2f%n", resultado);
                    System.out.println("Operação realizada com sucesso!");
                    break;

                case 3:
                    resultado = multiplicar(numero1, numero2);
                    System.out.printf("Resultado: %.2f%n", resultado);
                    System.out.println("Operação realizada com sucesso!");
                    break;

                case 4:
                    Double divisao = dividir(numero1, numero2);
                    if (divisao == null) {
                        System.out.println("Erro: divisão por zero não é permitida!");
                        operacaoValida = false;
                    } else {
                        System.out.printf("Resultado: %.2f%n", divisao);
                        System.out.println("Operação realizada com sucesso!");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando a calculadora...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    operacaoValida = false;
            }

            System.out.println();

        } while (opcao != 0);

        scanner.close();
        System.out.println("Programa finalizado.");
    }
}