import java.util.Scanner;

public class ContaPrimos {
    
    
    static boolean ehPrimo(int numero) {
        if (numero <= 1) return false;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int qtdPrimos = 0;

        System.out.println("Digite 10 números inteiros: ");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": \n");
            int num = scanner.nextInt();

            if (ehPrimo(num)) {
                qtdPrimos++;
            }
        }

        System.out.println("\nQuantidade de números primos digitados: " + qtdPrimos);

        scanner.close();
    }
}
