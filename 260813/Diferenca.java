public class Diferenca {

    public static void mostrarVetor(int[] v){
        int i;
        for(i=0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }

        System.out.println();
    }

    public static int[] Vetor1(){
        int[] v = {13, 24, 33, 4, 5, 6, 7, 8, 92, 10};
        return v;
    }

    public static int[] Vetor2(){
        int[] v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        return v;
    }

    public static int[] diferentes(int[] v, int[] z){
        int contador = 0;

        for (int i = 0; i < v.length; i++) {
            boolean encontrado = false;
            for (int j = 0; j < z.length; j++) {
                if (v[i] == z[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (encontrado) {
                contador++;
            }
        }

        int numerosDiferentes = v.length - contador;
        int[] saida = new int[numerosDiferentes];
        int contador2 = 0;

        for (int i = 0; i < v.length; i++) {
            boolean encontrado = false;
            for (int j = 0; j < z.length; j++) {
                if (v[i] == z[j]) {
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                saida[contador2] = v[i];
                contador2++;
            }
        }

        return saida;
    }

    public static void main(String[] args) {
        mostrarVetor(diferentes(Vetor1(), Vetor2()));
    }
    
}
