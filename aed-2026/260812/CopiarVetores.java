public class CopiarVetores {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] Vetor (int[] v){
        int[] copia = new int[v.length];
        copia = v;
        return copia;
    }
    
    public static void main(String[] args){
        int[] numeros = {5, 8, 4, 3, 2, 8, 2, 9, 3, 4, 9, 0 };

        mostrarVetor(Vetor(numeros));
    }
}
