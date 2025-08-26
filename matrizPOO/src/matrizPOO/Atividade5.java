package matrizPOO;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Atividade5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Quantas cartelas deseja gerar? ");
        int N = input.nextInt();

        final int NUMEROS = 6;
        int[][] cartelas = new int[N][NUMEROS];
        int[] sorteio = new int[NUMEROS];
        StringBuilder conteudo = new StringBuilder();

        Set<Integer> numerosSorteio = new HashSet<>();
        while (numerosSorteio.size() < NUMEROS) {
            numerosSorteio.add(rand.nextInt(60) + 1);
        }
        int idx = 0;
        for (int num : numerosSorteio) {
            sorteio[idx++] = num;
        }
        Arrays.sort(sorteio);

        for (int i = 0; i < N; i++) {
            Set<Integer> numerosCartela = new HashSet<>();
            while (numerosCartela.size() < NUMEROS) {
                numerosCartela.add(rand.nextInt(60) + 1);
            }
            idx = 0;
            for (int num : numerosCartela) {
                cartelas[i][idx++] = num;
            }
            Arrays.sort(cartelas[i]);
        }

        conteudo.append("Sorteio: " + Arrays.toString(sorteio) + "\n");

        for (int i = 0; i < N; i++) {
            int acertos = 0;
            conteudo.append("Cartela " + (i + 1) + ": " + Arrays.toString(cartelas[i]));

            for (int j = 0; j < NUMEROS; j++) {
                for (int k = 0; k < NUMEROS; k++) {
                    if (cartelas[i][j] == sorteio[k]) {
                        acertos++;
                    }
                }
            }
            conteudo.append(" - Acertos: " + acertos + "\n");
        }

        File caminhoArquivo = new File("Atividade5.txt");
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
