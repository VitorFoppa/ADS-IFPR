public class Insertion {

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

    public static void insertionSort(int[] v){
        int i,j;
        for(j=1;j<v.length;j++){
            i=j;
            while(i>0 && v[i] < v[i-1]){
                troca(v, i, i-1);
                i--;
            }
        }
    }

    public static void main(String[] args){

        int[] vetor = {4, 1, 7, 0, 8, 5, 2, 9, 6, 3};
        mostrarVetor(vetor);
        insertionSort(vetor);
        mostrarVetor(vetor);

    }
    
}
