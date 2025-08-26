package matrizPOO;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.awt.Desktop;

public class Atividade1 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		int tam, soma = 0, maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE, pares = 0, impares = 0, principal = 0, segundaria = 0, aux;
		double media = 0;
		StringBuilder conteudo = new StringBuilder();
		
		do {
			System.out.print("Informe o tamanho da matriz (3-11): ");
			 tam = input.nextInt();
			 
			 if (tam < 3 || tam > 11) {
				 System.out.println("O tamanho da matriz deve estar entre 3 e 11.");
			 }
		} while (tam < 3 || tam > 11);
		int[][] matriz = new int[tam][tam];
		
		for (int linha = 0; linha < tam; linha ++) {
			for (int coluna = 0; coluna < tam; coluna ++) {
				System.out.print("\nLinha: " + (linha+1) + ". Coluna: " + (coluna+1) + "\nInforme um numero: ");
				aux = input.nextInt();
				matriz[linha][coluna] = aux;
				soma += aux;
				
				if (aux > maior) {
					maior = aux;
				}
				if (aux < menor) {
					menor = aux;
				}
				
				if (aux % 2 == 0) {
					pares ++;
				} else {
					impares ++;
				}
				
				if (linha == coluna) {
					principal += aux;
				}
				
				if (linha + coluna == tam - 1) {
					segundaria += aux;
				}
			}
		}
		
		media = (double) soma/(tam*tam);
		
		conteudo.append("Soma: " + soma + 
				"\nMedia: " + String.format("%.2f", media) +
				"\nMaior: " + maior + 
				"\nMenor: " + menor +
				"\nPares: " + pares +
				"\nImpares: " + impares +
				"\nSoma da principal: " + principal + 
				"\nSoma da segundaria: " + segundaria + "\n\n");
		
		for (int linha = 0; linha < tam; linha ++) {
			for (int coluna = 0; coluna < tam; coluna ++) {
				conteudo.append(matriz[linha][coluna] + "	");
			}
			conteudo.append("\n");
		}
		
		System.out.print(conteudo);
		
		File caminhoArquivo = new File("Atividade1.txt");

        try (FileWriter writer = new FileWriter(caminhoArquivo, false)) {
            writer.write(conteudo.toString());
            System.out.println("Arquivo criado com sucesso!");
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
