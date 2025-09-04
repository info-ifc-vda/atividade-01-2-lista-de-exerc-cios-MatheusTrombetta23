import java.util.Scanner;

public class CampeonatoFutebol {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TIMES = 5;
        final int JOGADORES = 11;

        int qtdMenores18 = 0;
        double somaAlturas = 0;
        int totalJogadores = TIMES * JOGADORES;
        int qtdAcima80kg = 0;

        for (int t = 1; t <= TIMES; t++) {
            int somaIdadesTime = 0; 

            System.out.println("\n--- Time " + t + " ---");

            for (int j = 1; j <= JOGADORES; j++) {
                System.out.println("Jogador " + j + ":");

                System.out.print("Idade: \n");
                int idade = scanner.nextInt();

                System.out.print("Peso (kg): \n");
                double peso = scanner.nextDouble();

                System.out.print("Altura (m): \n");
                double altura = scanner.nextDouble();

                
                if (idade < 18) {
                    qtdMenores18++;
                }

                
                somaIdadesTime += idade;

                
                somaAlturas += altura;

                
                if (peso > 80) {
                    qtdAcima80kg++;
                }
            }

            
            double mediaIdadeTime = (double) somaIdadesTime / JOGADORES;
            System.out.printf("Média de idades do Time %d: %.2f anos%n", t, mediaIdadeTime);
        }

        
        double mediaAlturas = somaAlturas / totalJogadores;

        
        double porcentagemAcima80kg = (qtdAcima80kg * 100.0) / totalJogadores;

        
        System.out.println("\n--- Estatísticas do Campeonato ---");
        System.out.println("Quantidade de jogadores com idade < 18: " + qtdMenores18);
        System.out.printf("Média das alturas de todos os jogadores: %.2f m%n", mediaAlturas);
        System.out.printf("Porcentagem de jogadores com mais de 80kg: %.2f%%%n", porcentagemAcima80kg);

        scanner.close();
    }
}
