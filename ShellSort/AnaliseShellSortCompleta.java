import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseShellSortCompleta {

    public static void main(String[] args) {
        // Lista dos arquivos
        String[] arquivos = {
            "dados5.txt",
            "dados100.txt",
            "dados1000.txt",
            "dados10_mil.txt",
            "dados50_mil.txt",
            "dados100_mil.txt",
            "dados500_mil.txt"
        };

        System.out.println("Iniciando processamento com Shell Sort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            // 1. Leitura do arquivo
            String conteudo = new String(Files.readAllBytes(Paths.get(nomeArquivo)));

            // 2. Extração dos números (dentro dos colchetes)
            int inicio = conteudo.lastIndexOf("[") + 1;
            int fim = conteudo.lastIndexOf("]");
            String strNumeros = conteudo.substring(inicio, fim);

            // 3. Conversão para array de inteiros
            int[] vetor = Arrays.stream(strNumeros.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();

            int n = vetor.length;
            long movimentacoes = 0; // No Shell Sort, contamos atribuições/deslocamentos
            
            System.out.println("Arquivo: " + nomeArquivo + " | Elementos: " + n);
            
            // 4. Início da cronometragem
            long tempoInicial = System.currentTimeMillis();

            // 5. Algoritmo Shell Sort (Sequência de gaps de Shell: n/2)
            for (int gap = n / 2; gap > 0; gap /= 2) {
                // Realiza um "gapped insertion sort"
                for (int i = gap; i < n; i++) {
                    int temp = vetor[i];
                    int j;
                    
                    // Compara e desloca os elementos
                    for (j = i; j >= gap && vetor[j - gap] > temp; j -= gap) {
                        vetor[j] = vetor[j - gap];
                        movimentacoes++; 
                    }
                    vetor[j] = temp;
                }
            }

            // 6. Fim da cronometragem
            long tempoFinal = System.currentTimeMillis();
            long tempoTotal = tempoFinal - tempoInicial;

            // 7. Exibição dos resultados
            System.out.println(">> Total de Movimentações: " + movimentacoes);
            System.out.println(">> Tempo: " + tempoTotal + " ms (" + (tempoTotal / 1000.0) + " segundos)");
            System.out.println("--------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("Erro ao processar " + nomeArquivo + ": " + e.getMessage());
        }
    }
}