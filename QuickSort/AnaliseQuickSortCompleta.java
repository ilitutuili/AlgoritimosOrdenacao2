import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseQuickSortCompleta {

    // Variável global para contar as trocas em cada execução
    private static long trocas = 0;

    public static void main(String[] args) {
        // Lista exata dos arquivos
        String[] arquivos = {
            "dados5.txt",
            "dados100.txt",
            "dados1000.txt",
            "dados10_mil.txt",
            "dados50_mil.txt",
            "dados100_mil.txt",
            "dados500_mil.txt"
        };

        System.out.println("Iniciando processamento dos arquivos com Quick Sort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            // 1. Lê todo o conteúdo do arquivo
            String conteudo = new String(Files.readAllBytes(Paths.get(nomeArquivo)));

            // 2. Extrai os números de dentro dos colchetes
            int inicio = conteudo.lastIndexOf("[") + 1;
            int fim = conteudo.lastIndexOf("]");
            String strNumeros = conteudo.substring(inicio, fim);

            // 3. Converte a string em um array de inteiros
            int[] vetor = Arrays.stream(strNumeros.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();

            int n = vetor.length;
            trocas = 0; // Reseta o contador para o novo arquivo
            
            System.out.println("Arquivo: " + nomeArquivo + " | Elementos: " + n);
            
            // 4. Início da cronometragem
            long tempoInicial = System.currentTimeMillis();

            // 5. Algoritmo Quick Sort
            quickSort(vetor, 0, n - 1);

            // 6. Fim da cronometragem
            long tempoFinal = System.currentTimeMillis();
            long tempoTotal = tempoFinal - tempoInicial;

            // 7. Exibição dos resultados
            System.out.println(">> Total de Trocas: " + trocas);
            System.out.println(">> Tempo: " + tempoTotal + " ms (" + (tempoTotal / 1000.0) + " segundos)");
            System.out.println("--------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("Erro ao processar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    // Implementação do Quick Sort
    public static void quickSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            // Realiza a partição e obtém o índice do pivô
            int indicePivo = particao(vetor, inicio, fim);

            // Ordena recursivamente as sub-listas
            quickSort(vetor, inicio, indicePivo - 1);
            quickSort(vetor, indicePivo + 1, fim);
        }
    }

    private static int particao(int[] vetor, int inicio, int fim) {
        // Escolhemos o último elemento como pivô
        int pivo = vetor[fim];
        int i = (inicio - 1);

        for (int j = inicio; j < fim; j++) {
            // Se o elemento atual for menor ou igual ao pivô
            if (vetor[j] <= pivo) {
                i++;
                // Troca vetor[i] com vetor[j]
                swap(vetor, i, j);
            }
        }

        // Troca o pivô para sua posição correta
        swap(vetor, i + 1, fim);
        return i + 1;
    }

    private static void swap(int[] vetor, int i, int j) {
        if (i != j) {
            int temp = vetor[i];
            vetor[i] = vetor[j];
            vetor[j] = temp;
            trocas++; // Incrementa o contador de trocas
        }
    }
}