import java.util.Scanner;

public class ClassificaTriangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Digite os 3 ângulos do triângulo: \n");
        double ang1 = scanner.nextDouble();
        double ang2 = scanner.nextDouble();
        double ang3 = scanner.nextDouble();

        System.out.println("Digite os 3 lados do triângulo: \n");
        double lado1 = scanner.nextDouble();
        double lado2 = scanner.nextDouble();
        double lado3 = scanner.nextDouble();

        
        if (ang1 + ang2 + ang3 != 180) {
            System.out.println("Os ângulos informados não formam um triângulo!");
            return;
        }
        if (lado1 + lado2 <= lado3 || lado1 + lado3 <= lado2 || lado2 + lado3 <= lado1) {
            System.out.println("Os lados informados não formam um triângulo!");
            return;
        }

        
        String tipoAngulo;
        if (ang1 == 90 || ang2 == 90 || ang3 == 90) {
            tipoAngulo = "Retângulo";
        } else if (ang1 > 90 || ang2 > 90 || ang3 > 90) {
            tipoAngulo = "Obtusângulo";
        } else {
            tipoAngulo = "Acutângulo";
        }

        
        String tipoLado;
        if (lado1 == lado2 && lado2 == lado3) {
            tipoLado = "Equilátero";
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            tipoLado = "Isósceles";
        } else {
            tipoLado = "Escaleno";
        }

        
        System.out.println("\n--- Classificação do Triângulo ---");
        System.out.println("Pelo ângulo: " + tipoAngulo);
        System.out.println("Pelos lados: " + tipoLado);

        scanner.close();
    }
}
