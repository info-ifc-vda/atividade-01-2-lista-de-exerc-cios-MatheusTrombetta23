import java.util.Scanner;

public class TabelaValores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contadorLinhas = 0;

        while (true) {
            System.out.print("Digite um número (0 ou negativo para sair): \n");
            double valor = scanner.nextDouble();

            if (valor <= 0) {
                System.out.println("\nPrograma encerrado!");
                break;
            }

            
            if (contadorLinhas % 20 == 0) {
                System.out.printf("%-10s %-15s %-15s%n", "Valor", "Cubo", "Raiz Quadrada");
                System.out.println("---------------------------------------------------");
            }

            double cubo = Math.pow(valor, 3);
            double raiz = Math.sqrt(valor);

            System.out.printf("%-10.2f %-15.2f %-15.2f%n", valor, cubo, raiz);

            contadorLinhas++;
        }

        scanner.close();
    }
}
