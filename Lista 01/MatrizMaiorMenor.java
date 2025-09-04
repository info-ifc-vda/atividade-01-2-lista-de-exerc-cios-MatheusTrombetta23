import java.util.Scanner;

public class MatrizMaiorMenor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[][] matriz = new int[7][7];
        int[] maiorLinha = new int[7];
        int[] menorColuna = new int[7];

        
        System.out.println("Digite os 49 elementos da matriz 7x7:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        
        for (int i = 0; i < 7; i++) {
            int max = matriz[i][0];
            for (int j = 1; j < 7; j++) {
                if (matriz[i][j] > max) {
                    max = matriz[i][j];
                }
            }
            maiorLinha[i] = max;
        }

        
        for (int j = 0; j < 7; j++) {
            int min = matriz[0][j];
            for (int i = 1; i < 7; i++) {
                if (matriz[i][j] < min) {
                    min = matriz[i][j];
                }
            }
            menorColuna[j] = min;
        }

        
        System.out.println("\n--- Matriz 7x7 ---");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                System.out.printf("%4d", matriz[i][j]);
            }
            System.out.println();
        }

        
        System.out.println("\n--- Maior elemento de cada linha ---");
        for (int i = 0; i < 7; i++) {
            System.out.print(maiorLinha[i] + " ");
        }

        System.out.println("\n\n--- Menor elemento de cada coluna ---");
        for (int j = 0; j < 7; j++) {
            System.out.print(menorColuna[j] + " ");
        }

        scanner.close();
    }
}
