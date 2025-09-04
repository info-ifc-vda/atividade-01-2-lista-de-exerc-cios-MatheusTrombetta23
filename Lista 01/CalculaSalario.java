import java.util.Scanner;

public class CalculaSalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o número de horas trabalhadas: \n");
        double horasTrabalhadas = scanner.nextDouble();

        System.out.print("Digite o valor da hora trabalhada: \n");
        double valorHora = scanner.nextDouble();

        
        double salarioBruto = horasTrabalhadas * valorHora;
        double imposto = salarioBruto * 0.30; // 30%
        double salarioLiquido = salarioBruto - imposto;

        
        System.out.println("\n--- Demonstrativo de Pagamento ---");
        System.out.printf("Salário Bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("Imposto (30%%): R$ %.2f%n", imposto);
        System.out.printf("Salário a Receber: R$ %.2f%n", salarioLiquido);

        scanner.close();
    }
}
