import java.util.Scanner;

public class IntervaloFatorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada
        System.out.print("Digite o primeiro número: \n");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número: \n");
        int num2 = scanner.nextInt();

        
        int inicio = Math.min(num1, num2);
        int fim = Math.max(num1, num2);

       
        System.out.println("\n--- Fatoriais no intervalo [" + inicio + ", " + fim + "] ---");
        for (int i = inicio; i <= fim; i++) {
            if (i < 0) {
                System.out.printf("Não existe fatorial para número negativo (%d)%n", i);
            } else {
                long fatorial = 1;
                for (int j = 1; j <= i; j++) {
                    fatorial *= j;
                }
                System.out.printf("%d! = %d%n", i, fatorial);
            }
        }

        scanner.close();
    }
}
