package matrizPOO;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Atividade4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Quantidade de atletas: ");
        int N = input.nextInt();
        input.nextLine();
        final int SALTOS = 5;

        double[][] saltos = new double[N][SALTOS];
        double[] medias = new double[N];
        String[] nomes = new String[N];
        StringBuilder conteudo = new StringBuilder();

        double maiorMedia = Double.MIN_VALUE;
        double menorMedia = Double.MAX_VALUE;
        int indiceMaiorMedia = 0, indiceMenorMedia = 0;

        for (int i = 0; i < N; i++) {
            System.out.print("\nInforme o nome do atleta: ");
            nomes[i] = input.nextLine();

            double soma = 0;
            double menorSalto = Double.MAX_VALUE;

            for (int j = 0; j < SALTOS; j++) {
                System.out.print("Informe o salto " + (j + 1) + ": ");
                saltos[i][j] = input.nextDouble();

                if (saltos[i][j] < menorSalto) {
                    menorSalto = saltos[i][j];
                }
                soma += saltos[i][j];
            }

            input.nextLine();

            medias[i] = (soma - menorSalto) / (SALTOS - 1);
            System.out.println("Média do atleta " + nomes[i] + ": " + medias[i]);

            if (medias[i] > maiorMedia) {
                maiorMedia = medias[i];
                indiceMaiorMedia = i;
            }
            if (medias[i] < menorMedia) {
                menorMedia = medias[i];
                indiceMenorMedia = i;
            }
        }

        for (int i = 0; i < N; i++) {
            conteudo.append("\nAtleta: " + nomes[i]);
            for (int j = 0; j < SALTOS; j++) {
                conteudo.append("; Salto " + (j + 1) + ": " + saltos[i][j]);
            }
            conteudo.append("; Média: " + medias[i]);
        }

        conteudo.append("\n\nCampeão: " + nomes[indiceMaiorMedia] + " - Média: " + maiorMedia);
        conteudo.append("\nÚltimo lugar: " + nomes[indiceMenorMedia] + " - Média: " + menorMedia);

        File caminhoArquivo = new File("Atividade4.txt");
        try (FileWriter writer = new FileWriter(caminhoArquivo, false)) {
            writer.write(conteudo.toString());
            System.out.println("Arquivo criado com sucesso.");
        } catch (IOException e) {
            System.out.println("Ocorreu um erro ao criar/abrir o arquivo: " + e.getMessage());
        }

        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().open(caminhoArquivo);
            } catch (IOException e) {
                System.out.println("Não foi possível abrir o arquivo: " + e.getMessage());
            }
        }

        input.close();
    }
}
