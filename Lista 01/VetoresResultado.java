import java.util.ArrayList;
import java.util.Scanner;

public class VetoresResultado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] vetorA = new int[10];
        int[] vetorB = new int[5];

        
        System.out.println("Digite 10 números para o vetor A: \n");
        for (int i = 0; i < 10; i++) {
            vetorA[i] = scanner.nextInt();
        }

        
        System.out.println("Digite 5 números para o vetor B: \n");
        for (int i = 0; i < 5; i++) {
            vetorB[i] = scanner.nextInt();
        }

        ArrayList<Integer> vetorR1 = new ArrayList<>();
        ArrayList<Integer> vetorR2 = new ArrayList<>();

        
        for (int numA : vetorA) {
            if (numA % 2 == 0) {
                
                for (int numB : vetorB) {
                    vetorR1.add(numA + numB);
                }
            } else {
                
                int contDivisores = 0;
                for (int numB : vetorB) {
                    if (numA % numB == 0) {
                        contDivisores++;
                    }
                }
                vetorR2.add(contDivisores);
            }
        }

        
        System.out.println("\n--- Vetor R1 (pares de A somados a B) ---");
        System.out.println(vetorR1);

        System.out.println("\n--- Vetor R2 (qtde de divisores de ímpares de A em B) ---");
        System.out.println(vetorR2);

        scanner.close();
    }
}
