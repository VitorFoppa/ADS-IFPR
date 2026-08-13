public class VetorInteiros{

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] alocarInteiros (int v){
        int[] numeros = new int[v];
        return numeros;
    }

    public static void main(String[] args) {
        int[] vetor = alocarInteiros(10);
        mostrarVetor(vetor);
    }
}