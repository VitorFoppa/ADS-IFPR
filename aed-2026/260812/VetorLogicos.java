public class VetorLogicos {
    
    public static void mostrarVetor(boolean[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static boolean[] alocarLogicos (int v){
        boolean[] numeros = new boolean[v];
        return numeros;
    }

    public static void main(String[] args) {
        boolean[] vetor = alocarLogicos(10);
        mostrarVetor(vetor);
    }
}
