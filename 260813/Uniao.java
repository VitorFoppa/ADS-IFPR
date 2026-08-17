public class Uniao {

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

    public static int[] uniao(int[] v, int[] z) {
        int[] aux = new int[v.length + z.length];
        int contador = 0;


        for (int i = 0; i < v.length; i++) {
            boolean existe = false;

            for (int j = 0; j < contador; j++) {
                if (aux[j] == v[i]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                aux[contador] = v[i];
                contador++;
            }
        }

        for (int i = 0; i < z.length; i++) {
            boolean existe = false;

            for (int j = 0; j < contador; j++) {
                if (aux[j] == z[i]) {
                    existe = true;
                    break;
                }
            }

            if (!existe) {
                aux[contador] = z[i];
                contador++;
            }
        }

        int[] fim = new int[contador];
        for (int i = 0; i < contador; i++) {
            fim[i] = aux[i];
        }

        return fim;
    }

    public static void main(String[] args) {
        mostrarVetor(uniao(Vetor1(), Vetor2()));
    }
    
}
