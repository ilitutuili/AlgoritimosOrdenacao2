import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;

public class AnaliseMergeSortCompleta {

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

        System.out.println("Iniciando processamento com Merge Sort...\n");

        for (String nome : arquivos) {
            processarEOrdenar(nome);
        }
    }

    public static void processarEOrdenar(String nomeArquivo) {
        try {
            // 1. Leitura e extração (Mantendo sua lógica original)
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
            
            // 2. Início da cronometragem
            long tempoInicial = System.currentTimeMillis();

            // 3. Chamada do Merge Sort
            mergeSort(vetor, 0, n - 1);

            // 4. Fim da cronometragem
            long tempoFinal = System.currentTimeMillis();
            long tempoTotal = tempoFinal - tempoInicial;

            // 5. Exibição dos resultados
            System.out.println(">> Algoritmo: Merge Sort");
            System.out.println(">> Tempo: " + tempoTotal + " ms (" + (tempoTotal / 1000.0) + " segundos)");
            System.out.println("--------------------------------------------------\n");

        } catch (Exception e) {
            System.err.println("Erro ao processar " + nomeArquivo + ": " + e.getMessage());
        }
    }

    // --- Lógica do Merge Sort ---

    public static void mergeSort(int[] array, int esquerda, int direita) {
        if (esquerda < direita) {
            // Encontra o ponto médio
            int meio = esquerda + (direita - esquerda) / 2;

            // Ordena a primeira e a segunda metade
            mergeSort(array, esquerda, meio);
            mergeSort(array, meio + 1, direita);

            // Une as metades ordenadas
            merge(array, esquerda, meio, direita);
        }
    }

    private static void merge(int[] array, int esquerda, int meio, int direita) {
        // Tamanhos dos sub-arrays a serem mesclados
        int n1 = meio - esquerda + 1;
        int n2 = direita - meio;

        int[] esquerdaArray = new int[n1];
        int[] direitaArray = new int[n2];

        // Copia os dados para os arrays temporários
        for (int i = 0; i < n1; ++i) esquerdaArray[i] = array[esquerda + i];
        for (int j = 0; j < n2; ++j) direitaArray[j] = array[meio + 1 + j];

        // Índices iniciais dos sub-arrays e do array mesclado
        int i = 0, j = 0;
        int k = esquerda;

        while (i < n1 && j < n2) {
            if (esquerdaArray[i] <= direitaArray[j]) {
                array[k] = esquerdaArray[i];
                i++;
            } else {
                array[k] = direitaArray[j];
                j++;
            }
            k++;
        }

        // Copia elementos restantes de esquerdaArray[], se houver
        while (i < n1) {
            array[k] = esquerdaArray[i];
            i++;
            k++;
        }

        // Copia elementos restantes de direitaArray[], se houver
        while (j < n2) {
            array[k] = direitaArray[j];
            j++;
            k++;
        }
    }
}