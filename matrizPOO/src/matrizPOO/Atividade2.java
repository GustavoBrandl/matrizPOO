package matrizPOO;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.Desktop;

public class Atividade2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		final int TAM = 5;
		int maisBarato = 0;
		int maisCaro = 0;
		double[][] precos = new double[TAM][TAM];
		double[] media = new double[TAM], soma = new double[TAM];
		double aux, barato = Double.MAX_VALUE;
		double caro = -Double.MAX_VALUE;
		String[] mercados = new String[TAM], produtos = new String[TAM];
		StringBuilder conteudo = new StringBuilder();
		
		for (int i = 0; i < TAM; i ++) {
			System.out.print("Informe o nome do mercado " + (i+1) + ": ");
			mercados[i] = input.nextLine();
		}
		
		for (int i = 0; i < TAM; i ++) {
			System.out.print("Informe o nome do produto " + (i+1) + ": ");
			produtos[i] = input.nextLine();
		} 
		
		for (int linha = 0; linha < TAM; linha ++) {
			System.out.println(mercados[linha]);
			for (int coluna = 0; coluna < TAM; coluna ++) {
				System.out.print("Informe o preço do/da " + produtos[coluna] +": ");
				aux = input.nextDouble();
				precos[linha][coluna] = aux;
				soma[linha] += aux;
				media[coluna] += aux;
				
				if (linha == TAM-1) {
					media[coluna] /= (double) TAM;
				}
			}
		}

		for (int i = 0; i < TAM; i++) {
			if (soma[i] < barato) {
				barato = soma[i];
				maisBarato = i;
			}
			if (soma[i] > caro) {
				caro = soma[i];
				maisCaro = i;
			}
		}

		conteudo.append("		");
		for (int i = 0; i < TAM; i ++) {
			conteudo.append(produtos[i] + "	");
		}
		
		for (int linha = 0; linha < TAM; linha ++) {
			conteudo.append("\n\n" + mercados[linha] + ":		");
			for (int coluna = 0; coluna < TAM; coluna ++) {
				conteudo.append(precos[linha][coluna] + "R$	");
			}
			conteudo.append("");
		}
		
		for (int i = 0; i < TAM; i ++) {
			conteudo.append("\n\nMedia do/da " + produtos[i] + ": " + String.format("%.2f", media[i]) + "R$");
		}
		
		for (int i = 0; i < TAM; i ++) {
			conteudo.append("\nSoma do preços dos produtos do " + mercados[i] + ": " + String.format("%.2f", soma[i]) + "R$");
		}
		
		conteudo.append("\n\nMercado mais barato: " + mercados[maisBarato]);
		conteudo.append("\nMercado mais caro: " + mercados[maisCaro]);

		File caminhoArquivo = new File("Atividade2.txt");
		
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

