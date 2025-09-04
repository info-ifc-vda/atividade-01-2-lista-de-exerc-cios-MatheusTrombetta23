import java.util.Scanner;

public class ContaEnergia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o valor do salário mínimo: \n");
        double salarioMinimo = scanner.nextDouble();

        System.out.print("Digite a quantidade de quilowatts consumida: \n");
        double consumoKW = scanner.nextDouble();

        
        double valorKW = salarioMinimo * 0.01; 
        double valorConta = consumoKW * valorKW;

        
        System.out.println("\n--- Conta de Energia ---");
        System.out.printf("Valor de cada kW: R$ %.2f%n", valorKW);
        System.out.printf("Valor total a pagar: R$ %.2f%n", valorConta);

        scanner.close();
    }
}
