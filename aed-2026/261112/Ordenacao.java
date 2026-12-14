public class Ordenacao {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static void troca(int[] v, int i, int j){
        int tmp = v[i];
        v[i] = v[j];
        v[j] = tmp;
    }

    public static void bubbleSort(int[] v){
        int i, j, n;
        n = v.length;
        for(i=0;i<n;i++){ //percorre de 0 até n-1 (n-1 vezes)
            for(j=1;j<n-i;j++){ //percorre de 1 até n-i
                if(v[j]<v[j-1]){ //verifica se o elem. em j é menor que o elem. em j-1
                    troca(v, j, j-1); //caso seja menor, troca os elementos
                }
            }
        }
    }

    public static void main(String[] args){

        int[] vetor = {4, 1, 7, 0, 8, 5, 2, 9, 6, 3};
        mostrarVetor(vetor);
        bubbleSort(vetor);
        mostrarVetor(vetor);

    }
    
}
