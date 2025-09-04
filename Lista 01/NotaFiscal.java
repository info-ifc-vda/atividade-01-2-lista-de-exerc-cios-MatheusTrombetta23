import java.util.Scanner;

public class NotaFiscal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o código do produto: \n");
        int codigo = scanner.nextInt();

        System.out.print("Digite a quantidade comprada: \n");
        int quantidade = scanner.nextInt();

        double precoUnitario = 0;

        
        if (codigo >= 1 && codigo <= 10) {
            precoUnitario = 10.0;
        } else if (codigo >= 11 && codigo <= 20) {
            precoUnitario = 15.0;
        } else if (codigo >= 21 && codigo <= 30) {
            precoUnitario = 20.0;
        } else if (codigo >= 31 && codigo <= 40) {
            precoUnitario = 40.0;
        } else {
            System.out.println("Código inválido!");
            return;
        }

        
        double precoTotal = precoUnitario * quantidade;

        double desconto;
        if (precoTotal <= 250) {
            desconto = precoTotal * 0.05; 
        } else if (precoTotal <= 500) {
            desconto = precoTotal * 0.10; 
        } else {
            desconto = precoTotal * 0.15; 
        }

        double precoFinal = precoTotal - desconto;

        
        System.out.println("\n--- Nota Fiscal ---");
        System.out.printf("Preço Unitário: R$ %.2f%n", precoUnitario);
        System.out.printf("Preço Total: R$ %.2f%n", precoTotal);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Preço Final: R$ %.2f%n", precoFinal);

        scanner.close();
    }
}
