public class VetorReais {

    public static void mostrarVetor(double[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static double[] alocarInteiros (int v){
        double[] numeros = new double[v];
        return numeros;
    }

    public static void main(String[] args) {
        double[] vetor = alocarInteiros(10);
        mostrarVetor(vetor);
    }
}
