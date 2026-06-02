import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseRadixSortCompleta {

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

        System.out.println("Iniciando processamento com Radix Sort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            // 1. Leitura do arquivo
            String conteudo = new String(Files.readAllBytes(Paths.get(nomeArquivo)));

            // 2. Extração dos números
            int inicio = conteudo.lastIndexOf("[") + 1;
            int fim = conteudo.lastIndexOf("]");
            String strNumeros = conteudo.substring(inicio, fim);

            // 3. Conversão para array de inteiros
            int[] vetor = Arrays.stream(strNumeros.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();

            int n = vetor.length;
            System.out.println("Arquivo: " + nomeArquivo + " | Elementos: " + n);

            // 4. Início da cronometragem
            long tempoInicial = System.currentTimeMillis();

            // 5. Algoritmo Radix Sort
            radixSort(vetor);

            // 6. Fim da cronometragem
            long tempoFinal = System.currentTimeMillis();
            long tempoTotal = tempoFinal - tempoInicial;

            // 7. Exibição dos resultados
            // Nota: Radix Sort não utiliza "trocas" (swaps) como o Bubble Sort, 
            // ele distribui os elementos em baldes (buckets).
            System.out.println(">> Tempo: " + tempoTotal + " ms (" + (tempoTotal / 1000.0) + " segundos)");
            System.out.println("--------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("Erro ao processar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    // Implementação do Radix Sort
    public static void radixSort(int[] arr) {
        if (arr.length == 0) return;

        // Passo A: Encontrar o valor mínimo para lidar com negativos
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
        }

        // Passo B: Se houver negativos, desloca tudo para o campo positivo
        if (min < 0) {
            for (int i = 0; i < arr.length; i++) {
                arr[i] -= min;
            }
        }

        // Passo C: Encontrar o máximo para saber a quantidade de dígitos
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        // Passo D: Aplicar o Counting Sort para cada dígito (unidade, dezena, centena...)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortParaRadix(arr, exp);
        }

        // Passo E: Deslocar de volta para os valores originais
        if (min < 0) {
            for (int i = 0; i < arr.length; i++) {
                arr[i] += min;
            }
        }
    }

    // Helper: Counting Sort usado como sub-rotina estável
    private static void countingSortParaRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] saida = new int[n];
        int[] contagem = new int[10];

        // Conta as ocorrências dos dígitos na posição atual (exp)
        for (int i = 0; i < n; i++) {
            int digito = (arr[i] / exp) % 10;
            contagem[digito]++;
        }

        // Ajusta a contagem para indicar a posição correta no array de saída
        for (int i = 1; i < 10; i++) {
            contagem[i] += contagem[i - 1];
        }

        // Constrói o array de saída de trás para frente (garante estabilidade)
        for (int i = n - 1; i >= 0; i--) {
            int digito = (arr[i] / exp) % 10;
            saida[contagem[digito] - 1] = arr[i];
            contagem[digito]--;
        }

        // Copia o array de saída de volta para o original
        System.arraycopy(saida, 0, arr, 0, n);
    }
}