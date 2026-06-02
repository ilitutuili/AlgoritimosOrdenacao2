import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseTimSortCompleta {

    // O RUN define o tamanho dos pequenos blocos que serão ordenados via Insertion Sort
    private static final int RUN = 32;

    public static void main(String[] args) {
        String[] arquivos = {
            "dados5.txt",
            "dados100.txt",
            "dados1000.txt",
            "dados10_mil.txt",
            "dados50_mil.txt",
            "dados100_mil.txt",
            "dados500_mil.txt"
        };

        System.out.println("Iniciando processamento com TimSort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            String conteudo = new String(Files.readAllBytes(Paths.get(nomeArquivo)));

            int inicio = conteudo.lastIndexOf("[") + 1;
            int fim = conteudo.lastIndexOf("]");
            String strNumeros = conteudo.substring(inicio, fim);

            int[] vetor = Arrays.stream(strNumeros.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();

            int n = vetor.length;
            System.out.println("Arquivo: " + nomeArquivo + " | Elementos: " + n);
            
            long tempoInicial = System.currentTimeMillis();

            // --- INÍCIO DO TIMSORT ---
            timSort(vetor, n);
            // -------------------------

            long tempoFinal = System.currentTimeMillis();
            long tempoTotal = tempoFinal - tempoInicial;

            System.out.println(">> Tempo: " + tempoTotal + " ms (" + (tempoTotal / 1000.0) + " segundos)");
            System.out.println("--------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("Erro ao processar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    // Ordena pequenos segmentos usando Insertion Sort
    public static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int temp = arr[i];
            int j = i - 1;
            while (j >= left && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = temp;
        }
    }

    // Combina dois blocos ordenados (Merge)
    public static void merge(int[] arr, int l, int m, int r) {
        int len1 = m - l + 1, len2 = r - m;
        int[] left = new int[len1];
        int[] right = new int[len2];
        System.arraycopy(arr, l, left, 0, len1);
        System.arraycopy(arr, m + 1, right, 0, len2);

        int i = 0, j = 0, k = l;
        while (i < len1 && j < len2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i++];
            } else {
                arr[k] = right[j++];
            }
            k++;
        }
        while (i < len1) arr[k++] = left[i++];
        while (j < len2) arr[k++] = right[j++];
    }

    public static void timSort(int[] arr, int n) {
        // 1. Ordena sub-arrays de tamanho RUN
        for (int i = 0; i < n; i += RUN) {
            insertionSort(arr, i, Math.min((i + RUN - 1), (n - 1)));
        }

        // 2. Começa a mesclar a partir do tamanho RUN
        for (int size = RUN; size < n; size = 2 * size) {
            for (int left = 0; left < n; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min((left + 2 * size - 1), (n - 1));

                if (mid < right) {
                    merge(arr, left, mid, right);
                }
            }
        }
    }
}