
public class MergeSort{

    public static void main(String[] args){

        //Ordenação de dados com MergeSort
        //Logica: Precisa ir dividindo o vetor em 2 (esquerda e direita) com chamadas recursivas
        //ate que contenha 1 elemento, pois quando contem apenas 1 elemento esse vetor esta ordenada
        //volto fazendo a junção dessas separações ordenando os elementos

        //ponto ruim: preciso conter memorias auxiliares

        int[] vetor = {42, 7, 13, 89, 21, 5, 64};

        System.out.println("Vetor desordenado:");
        for (int i : vetor) {
            System.out.print(" " + i);
        }

        mergeSort(vetor, 0, 6);

        System.out.println();
        System.out.println("Vetor ordenado:");
        for (int i : vetor) {
            System.out.print(" " + i);
        }
    }

    public static void merge(int vetor[], int inicio, int meio, int fim){
        int tamanho1 = meio - inicio + 1;
        int tamanho2 = fim - meio;

        int[] esquerda = new int[tamanho1];
        int[] direita = new int[tamanho2];

        for(int i=0; i<tamanho1; i++){
            esquerda[i] = vetor[inicio+i];
        }
        for(int j=0; j<tamanho2; j++){
            direita[j] = vetor[meio + 1 + j];
        }

        int i=0, j=0, k=inicio;
    
        while (i < tamanho1 && j < tamanho2) {
            if(esquerda[i] <= direita[j]){
                vetor[k] = esquerda[i];
                i++;
            }
            else{
                vetor[k] = direita[j];
                j++;
            }
            k++;
        }

        while (i < tamanho1) {
            vetor[k] = esquerda[i];
            i++;
            k++;
        }

        while (j < tamanho2) {
            vetor[k] = direita[j];
            j++;
            k++;
        }

    }
 

    public static void mergeSort(int[] vetor, int inicio, int fim){
        if(inicio < fim){
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio+1, fim);
            merge(vetor, inicio, meio, fim);
        }        
    }
}
