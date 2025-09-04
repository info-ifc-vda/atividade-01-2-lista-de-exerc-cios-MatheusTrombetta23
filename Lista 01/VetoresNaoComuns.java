import java.util.ArrayList;
import java.util.Scanner;

public class VetoresNaoComuns {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetorA = new int[10];
        int[] vetorB = new int[10];
        ArrayList<Integer> vetorC = new ArrayList<>();

        
        System.out.println("Digite 10 números para o vetor A: \n");
        for (int i = 0; i < 10; i++) {
            vetorA[i] = scanner.nextInt();
        }

        
        System.out.println("Digite 10 números para o vetor B: \n");
        for (int i = 0; i < 10; i++) {
            vetorB[i] = scanner.nextInt();
        }

        
        for (int i = 0; i < 10; i++) {
            boolean encontrado = false;
            for (int j = 0; j < 10; j++) {
                if (vetorA[i] == vetorB[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado && !vetorC.contains(vetorA[i])) {
                vetorC.add(vetorA[i]);
            }
        }

        
        for (int i = 0; i < 10; i++) {
            boolean encontrado = false;
            for (int j = 0; j < 10; j++) {
                if (vetorB[i] == vetorA[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado && !vetorC.contains(vetorB[i])) {
                vetorC.add(vetorB[i]);
            }
        }

        
        System.out.println("\nVetor dos números não comuns:");
        if (vetorC.isEmpty()) {
            System.out.println("Não há números não comuns.");
        } else {
            for (int num : vetorC) {
                System.out.print(num + " ");
            }
        }

        scanner.close();
    }
}
