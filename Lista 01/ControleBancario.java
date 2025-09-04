import java.util.Scanner;

public class ControleBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int N = 10;
        int[] codigos = new int[N];
        double[] saldos = new double[N];

        
        System.out.println("--- Cadastro de Contas ---");
        for (int i = 0; i < N; i++) {
            int codigo;
            boolean existe;

            
            do {
                existe = false;
                System.out.print("Digite o código da conta " + (i + 1) + ": ");
                codigo = scanner.nextInt();

                for (int j = 0; j < i; j++) {
                    if (codigos[j] == codigo) {
                        existe = true;
                        System.out.println("⚠️ Código já cadastrado! Digite outro.");
                        break;
                    }
                }
            } while (existe);

            codigos[i] = codigo;

            System.out.print("Digite o saldo inicial da conta: R$ ");
            saldos[i] = scanner.nextDouble();
        }

        
        int opcao;
        do {
            System.out.println("\n--- Menu Bancário ---");
            System.out.println("1 - Efetuar depósito");
            System.out.println("2 - Efetuar saque");
            System.out.println("3 - Consultar ativo bancário");
            System.out.println("4 - Finalizar programa");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> { 
                    System.out.print("Digite o código da conta: ");
                    int codigo = scanner.nextInt();
                    int pos = buscarConta(codigos, codigo);

                    if (pos == -1) {
                        System.out.println("⚠️ Conta não encontrada!");
                    } else {
                        System.out.print("Digite o valor do depósito: R$ ");
                        double valor = scanner.nextDouble();
                        if (valor > 0) {
                            saldos[pos] += valor;
                            System.out.printf("✅ Depósito realizado! Novo saldo: R$ %.2f%n", saldos[pos]);
                        } else {
                            System.out.println("⚠️ Valor inválido!");
                        }
                    }
                }
                case 2 -> { 
                    System.out.print("Digite o código da conta: ");
                    int codigo = scanner.nextInt();
                    int pos = buscarConta(codigos, codigo);

                    if (pos == -1) {
                        System.out.println("⚠️ Conta não encontrada!");
                    } else {
                        System.out.print("Digite o valor do saque: R$ ");
                        double valor = scanner.nextDouble();
                        if (valor > 0 && valor <= saldos[pos]) {
                            saldos[pos] -= valor;
                            System.out.printf("✅ Saque realizado! Novo saldo: R$ %.2f%n", saldos[pos]);
                        } else {
                            System.out.println("⚠️ Saldo insuficiente ou valor inválido!");
                        }
                    }
                }
                case 3 -> { 
                    double total = 0;
                    for (double saldo : saldos) {
                        total += saldo;
                    }
                    System.out.printf("💰 Ativo bancário total: R$ %.2f%n", total);
                }
                case 4 -> System.out.println("👋 Programa finalizado.");
                default -> System.out.println("⚠️ Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }

    
    static int buscarConta(int[] codigos, int codigo) {
        for (int i = 0; i < codigos.length; i++) {
            if (codigos[i] == codigo) {
                return i;
            }
        }
        return -1; 
    }
}
