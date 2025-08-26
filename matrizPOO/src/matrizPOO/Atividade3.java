package matrizPOO;
import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Atividade3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Quantidade de alunos: ");
		int TAM = input.nextInt();
		input.nextLine();
		final int NOTAS = 2;
		double[][] notas = new double[TAM][NOTAS];
		double[] medias = new double[TAM];
		double mediaGeral = 0, maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE, maiorMedia = Double.MIN_VALUE, menorMedia = Double.MAX_VALUE;
		int maiorIndice = 0, menorIndice = 0, indiceMaiorMedia = 0, indiceMenorMedia = 0;
		String[] nomes = new String[TAM];
		StringBuilder conteudo = new StringBuilder();

		for (int linha = 0; linha < TAM; linha ++) {
		    System.out.print("\nInforme o nome do aluno: ");
		    nomes[linha] = input.nextLine();
		    for (int coluna = 0; coluna < NOTAS; coluna ++) {
		        System.out.print("Informe a nota " + (coluna+1) + ": ");
		        notas[linha][coluna] = input.nextDouble();

		        if (notas[linha][coluna] > maior) {
		            maior = notas[linha][coluna];
		            maiorIndice = linha;
		        }

		        if (notas[linha][coluna] < menor) {
		            menor = notas[linha][coluna];
		            menorIndice = linha;
		        }

		        medias[linha] += notas[linha][coluna];
		        
		        if (medias[linha] > maiorMedia) {
		            maiorMedia = medias[linha];
		            indiceMaiorMedia = linha;
		        }
		        
		        if (medias[linha] < menorMedia) {
		            menorMedia = medias[linha];
		            indiceMenorMedia = linha;
		        }
		    }
		    
		    medias[linha] /= NOTAS;
		    mediaGeral += medias[linha];
		    input.nextLine();
		}

		
		for (int linha = 0; linha < TAM; linha ++) {
			conteudo.append("\nAluno: " + nomes[linha]);
			for (int coluna = 0; coluna < NOTAS; coluna ++) {
				conteudo.append("; Nota " + (coluna+1) + ": " + notas[linha][coluna]);
			}
			conteudo.append("; Media: " + medias[linha]);
		}
		
		conteudo.append("\n\nMedia geral da turma: " + mediaGeral +
				"\nMenor nota: " + nomes[menorIndice] + " - " + menor +
				"\nMaior nota: " + nomes[maiorIndice] + " - " + maior +
				"\nMaior média: " + nomes[indiceMaiorMedia] + " - " + maiorMedia +
				"\nMenor média: " + nomes[indiceMenorMedia] + " - " + menorMedia);
		
		conteudo.append("\nAlunos acima da média geral da turma: ");
		for (int i = 0; i < TAM; i ++) {
			if (medias[i] >= mediaGeral) {
				conteudo.append("\n" + nomes[i]);
			}
		}
		
		conteudo.append("\nAlunos abaixo da média geral da turma: ");
		for (int i = 0; i < TAM; i ++) {
			if (medias[i] < mediaGeral) {
				conteudo.append("\n" + nomes[i]);
			}
		}
		
		File caminhoArquivo = new File("Atividade3.txt");
		
		try(FileWriter writer = new FileWriter (caminhoArquivo, false)){
			writer.write(conteudo.toString());
			System.out.println("Arquivo criado com sucessso");
		} catch (IOException e) {
			System.out.println("Ocorreu um erro ao criar/abrir o arquivo.");
		}
		
		if(Desktop.isDesktopSupported()) {
			try {
				Desktop.getDesktop().open(caminhoArquivo);
			} catch (IOException e) {
				System.out.println("Não foi possível abrir o arquivo: " + e.getMessage());
			}
		}
		
		input.close();
	}

}
