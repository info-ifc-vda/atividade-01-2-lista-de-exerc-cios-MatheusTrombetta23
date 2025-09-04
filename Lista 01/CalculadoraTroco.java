import java.util.Scanner;

public class CalculadoraTroco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o valor da compra: R$ \n");
        int compra = scanner.nextInt();

        System.out.print("Digite o valor pago: R$ \n");
        int pago = scanner.nextInt();

        if (pago < compra) {
            System.out.println("Valor pago insuficiente!");
        } else {
            int troco = pago - compra;
            System.out.println("\nTroco: R$ " + troco);

            
            int[] cedulas = {100, 50, 20, 10, 5, 2, 1};

            System.out.println("--- Distribuição do Troco ---");
            for (int cedula : cedulas) {
                int qtd = troco / cedula;  
                troco = troco % cedula;    
                if (qtd > 0) {
                    System.out.println(qtd + " nota(s) de R$ " + cedula);
                }
            }
        }

        scanner.close();
    }
}
