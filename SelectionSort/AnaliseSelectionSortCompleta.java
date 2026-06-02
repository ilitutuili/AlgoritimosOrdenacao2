import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseSelectionSortCompleta {

    public static void main(String[] args) {
        // Lista exata dos seus 7 arquivos
        String[] arquivos = {
            "dados5.txt",
            "dados100.txt",
            "dados1000.txt",
            "dados10_mil.txt",
            "dados50_mil.txt",
            "dados100_mil.txt",
            "dados500_mil.txt"
        };

        System.out.println("Iniciando processamento dos arquivos com Selection Sort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            // 1. Lê todo o conteúdo do arquivo
            String conteudo = new String(Files.readAllBytes(Paths.get(nomeArquivo)));

            // 2. Extrai os números (dentro dos colchetes)
            int inicio = conteudo.lastIndexOf("[") + 1;
            int fim = conteudo.lastIndexOf("]");
            String strNumeros = conteudo.substring(inicio, fim);

            // 3. Converte a string em um array de inteiros
            int[] vetor = Arrays.stream(strNumeros.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();

            int n = vetor.length;
            long trocas = 0;
            
            System.out.println("Arquivo: " + nomeArquivo + " | Elementos: " + n);
            
            // 4. Início da cronometragem
            long tempoInicial = System.currentTimeMillis();

            // 5. Algoritmo Selection Sort
            for (int i = 0; i < n - 1; i++) {
                int indiceMenor = i;
                
                // Procura o menor elemento no restante do array
                for (int j = i + 1; j < n; j++) {
                    if (vetor[j] < vetor[indiceMenor]) {
                        indiceMenor = j;
                    }
                }

                // Se o menor elemento não for o atual, realiza a troca
                if (indiceMenor != i) {
                    int temp = vetor[indiceMenor];
                    vetor[indiceMenor] = vetor[i];
                    vetor[i] = temp;
                    trocas++;
                }
            }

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
}